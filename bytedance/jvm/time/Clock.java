package bytedance.jvm.time;

import X.InterfaceC2375381Hrx;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes49.dex */
public abstract class Clock {
    public abstract ZoneId getZone();

    public abstract Instant instant();

    public abstract Clock withZone(ZoneId zoneId);

    /* loaded from: classes47.dex */
    public static final class FixedClock extends Clock implements Serializable {
        public static final long serialVersionUID = 7430389292664866958L;
        public final Instant instant;
        public final ZoneId zone;

        @Override // bytedance.jvm.time.Clock
        public ZoneId getZone() {
            return this.zone;
        }

        @Override // bytedance.jvm.time.Clock
        public Instant instant() {
            return this.instant;
        }

        @Override // bytedance.jvm.time.Clock
        public long millis() {
            return this.instant.toEpochMilli();
        }

        @Override // bytedance.jvm.time.Clock
        public int hashCode() {
            return this.instant.hashCode() ^ this.zone.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FixedClock[");
            sb.append(this.instant);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.zone);
            sb.append("]");
            return StringBuilderCache.release(sb);
        }

        @Override // bytedance.jvm.time.Clock
        public boolean equals(Object obj) {
            if (!(obj instanceof FixedClock)) {
                return false;
            }
            FixedClock fixedClock = (FixedClock) obj;
            if (!this.instant.equals(fixedClock.instant) || !this.zone.equals(fixedClock.zone)) {
                return false;
            }
            return true;
        }

        @Override // bytedance.jvm.time.Clock
        public Clock withZone(ZoneId zoneId) {
            if (zoneId.equals(this.zone)) {
                return this;
            }
            return new FixedClock(this.instant, zoneId);
        }

        public FixedClock(Instant instant, ZoneId zoneId) {
            this.instant = instant;
            this.zone = zoneId;
        }
    }

    /* loaded from: classes47.dex */
    public static final class SystemClock extends Clock implements Serializable {
        public static final long OFFSET_SEED = (System.currentTimeMillis() / 1000) - 1024;
        public static final SystemClock UTC = new SystemClock(ZoneOffset.UTC);
        public static final long serialVersionUID = 6740630888130243051L;
        public final ZoneId zone;

        @Override // bytedance.jvm.time.Clock
        public ZoneId getZone() {
            return this.zone;
        }

        @Override // bytedance.jvm.time.Clock
        public long millis() {
            return System.currentTimeMillis();
        }

        @Override // bytedance.jvm.time.Clock
        public int hashCode() {
            return this.zone.hashCode() + 1;
        }

        @Override // bytedance.jvm.time.Clock
        public Instant instant() {
            return Instant.ofEpochMilli(millis());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SystemClock[");
            sb.append(this.zone);
            sb.append("]");
            return StringBuilderCache.release(sb);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
        }

        public SystemClock(ZoneId zoneId) {
            this.zone = zoneId;
        }

        @Override // bytedance.jvm.time.Clock
        public Clock withZone(ZoneId zoneId) {
            if (zoneId.equals(this.zone)) {
                return this;
            }
            return new SystemClock(zoneId);
        }

        @Override // bytedance.jvm.time.Clock
        public boolean equals(Object obj) {
            if (obj instanceof SystemClock) {
                return this.zone.equals(((SystemClock) obj).zone);
            }
            return false;
        }
    }

    public static Clock systemUTC() {
        return SystemClock.UTC;
    }

    public static final class OffsetClock extends Clock implements Serializable {
        public static final long serialVersionUID = 2007484719125426256L;
        public final Clock baseClock;
        public final Duration offset;

        @Override // bytedance.jvm.time.Clock
        public ZoneId getZone() {
            return this.baseClock.getZone();
        }

        @Override // bytedance.jvm.time.Clock
        public int hashCode() {
            return this.baseClock.hashCode() ^ this.offset.hashCode();
        }

        @Override // bytedance.jvm.time.Clock
        public Instant instant() {
            return this.baseClock.instant().plus((InterfaceC2375381Hrx) this.offset);
        }

        @Override // bytedance.jvm.time.Clock
        public long millis() {
            boolean z;
            long jMillis = this.baseClock.millis();
            long millis = this.offset.toMillis();
            long j = jMillis + millis;
            boolean z2 = true;
            if ((millis ^ jMillis) < 0) {
                z = true;
            } else {
                z = false;
            }
            if ((jMillis ^ j) < 0) {
                z2 = false;
            }
            if (z | z2) {
                return j;
            }
            throw new ArithmeticException();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OffsetClock[");
            sb.append(this.baseClock);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.offset);
            sb.append("]");
            return StringBuilderCache.release(sb);
        }

        @Override // bytedance.jvm.time.Clock
        public boolean equals(Object obj) {
            if (!(obj instanceof OffsetClock)) {
                return false;
            }
            OffsetClock offsetClock = (OffsetClock) obj;
            if (!this.baseClock.equals(offsetClock.baseClock) || !this.offset.equals(offsetClock.offset)) {
                return false;
            }
            return true;
        }

        @Override // bytedance.jvm.time.Clock
        public Clock withZone(ZoneId zoneId) {
            if (zoneId.equals(this.baseClock.getZone())) {
                return this;
            }
            return new OffsetClock(this.baseClock.withZone(zoneId), this.offset);
        }

        public OffsetClock(Clock clock, Duration duration) {
            this.baseClock = clock;
            this.offset = duration;
        }
    }

    public static final class TickClock extends Clock implements Serializable {
        public static final long serialVersionUID = 6504659149906368850L;
        public final Clock baseClock;
        public final long tickNanos;

        @Override // bytedance.jvm.time.Clock
        public ZoneId getZone() {
            return this.baseClock.getZone();
        }

        @Override // bytedance.jvm.time.Clock
        public int hashCode() {
            int iHashCode = this.baseClock.hashCode();
            long j = this.tickNanos;
            return iHashCode ^ ((int) (j ^ (j >>> 32)));
        }

        @Override // bytedance.jvm.time.Clock
        public long millis() {
            long jMillis = this.baseClock.millis();
            long j = this.tickNanos / 1000000;
            long j2 = jMillis % j;
            long j3 = 0;
            if (j2 != 0) {
                if ((((jMillis ^ j) >> 63) | 1) <= 0) {
                    j2 += j;
                }
                j3 = j2;
            }
            return jMillis - j3;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TickClock[");
            sb.append(this.baseClock);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(Duration.ofNanos(this.tickNanos));
            sb.append("]");
            return StringBuilderCache.release(sb);
        }

        @Override // bytedance.jvm.time.Clock
        public Instant instant() {
            long j = 0;
            if (this.tickNanos % 1000000 == 0) {
                long jMillis = this.baseClock.millis();
                long j2 = this.tickNanos / 1000000;
                long j3 = jMillis % j2;
                if (j3 != 0) {
                    if ((((jMillis ^ j2) >> 63) | 1) <= 0) {
                        j3 += j2;
                    }
                    j = j3;
                }
                return Instant.ofEpochMilli(jMillis - j);
            }
            Instant instant = this.baseClock.instant();
            long nano = instant.getNano();
            long j4 = this.tickNanos;
            long j5 = nano % j4;
            if (j5 != 0) {
                if ((((nano ^ j4) >> 63) | 1) <= 0) {
                    j5 += j4;
                }
                j = j5;
            }
            return instant.minusNanos(j);
        }

        @Override // bytedance.jvm.time.Clock
        public boolean equals(Object obj) {
            if (!(obj instanceof TickClock)) {
                return false;
            }
            TickClock tickClock = (TickClock) obj;
            if (!this.baseClock.equals(tickClock.baseClock) || this.tickNanos != tickClock.tickNanos) {
                return false;
            }
            return true;
        }

        @Override // bytedance.jvm.time.Clock
        public Clock withZone(ZoneId zoneId) {
            if (zoneId.equals(this.baseClock.getZone())) {
                return this;
            }
            return new TickClock(this.baseClock.withZone(zoneId), this.tickNanos);
        }

        public TickClock(Clock clock, long j) {
            this.baseClock = clock;
            this.tickNanos = j;
        }
    }

    public int hashCode() {
        return super.hashCode();
    }

    public static Clock systemDefaultZone() {
        return new SystemClock(ZoneId.systemDefault());
    }

    public long millis() {
        return instant().toEpochMilli();
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public static Clock tickMillis(ZoneId zoneId) {
        return new TickClock(system(zoneId), 1000000L);
    }

    public static Clock tickMinutes(ZoneId zoneId) {
        return new TickClock(system(zoneId), 60000000000L);
    }

    public static Clock tickSeconds(ZoneId zoneId) {
        return new TickClock(system(zoneId), 1000000000L);
    }

    public static Clock system(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId == ZoneOffset.UTC) {
            return SystemClock.UTC;
        }
        return new SystemClock(zoneId);
    }

    public static Clock fixed(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "fixedInstant");
        Objects.requireNonNull(zoneId, "zone");
        return new FixedClock(instant, zoneId);
    }

    public static Clock offset(Clock clock, Duration duration) {
        Objects.requireNonNull(clock, "baseClock");
        Objects.requireNonNull(duration, "offsetDuration");
        if (duration.equals(Duration.ZERO)) {
            return clock;
        }
        return new OffsetClock(clock, duration);
    }

    public static Clock tick(Clock clock, Duration duration) {
        Objects.requireNonNull(clock, "baseClock");
        Objects.requireNonNull(duration, "tickDuration");
        if (!duration.isNegative()) {
            long nanos = duration.toNanos();
            if (nanos % 1000000 != 0 && 1000000000 % nanos != 0) {
                throw new IllegalArgumentException("Invalid tick duration");
            }
            if (nanos <= 1) {
                return clock;
            }
            return new TickClock(clock, nanos);
        }
        throw new IllegalArgumentException("Tick duration must not be negative");
    }
}
