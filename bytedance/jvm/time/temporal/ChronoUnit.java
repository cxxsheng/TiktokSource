package bytedance.jvm.time.temporal;

import X.InterfaceC2375371Hrw;
import X.InterfaceC2375501Hs9;
import bytedance.jvm.time.Duration;

/* loaded from: classes49.dex */
public enum ChronoUnit implements InterfaceC2375501Hs9 {
    NANOS("Nanos", Duration.ofNanos(1)),
    MICROS("Micros", Duration.ofNanos(1000)),
    MILLIS("Millis", Duration.ofNanos(1000000)),
    SECONDS("Seconds", Duration.ofSeconds(1)),
    MINUTES("Minutes", Duration.ofSeconds(60)),
    HOURS("Hours", Duration.ofSeconds(3600)),
    HALF_DAYS("HalfDays", Duration.ofSeconds(43200)),
    DAYS("Days", Duration.ofSeconds(86400)),
    WEEKS("Weeks", Duration.ofSeconds(604800)),
    MONTHS("Months", Duration.ofSeconds(2629746)),
    YEARS("Years", Duration.ofSeconds(31556952)),
    DECADES("Decades", Duration.ofSeconds(315569520)),
    CENTURIES("Centuries", Duration.ofSeconds(3155695200L)),
    MILLENNIA("Millennia", Duration.ofSeconds(31556952000L)),
    ERAS("Eras", Duration.ofSeconds(31556952000000000L)),
    FOREVER("Forever", Duration.ofSeconds(Long.MAX_VALUE, 999999999));

    public final Duration duration;
    public final String name;

    @Override // X.InterfaceC2375501Hs9
    public Duration getDuration() {
        return this.duration;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.name;
    }

    @Override // X.InterfaceC2375501Hs9
    public boolean isDateBased() {
        if (compareTo(DAYS) >= 0 && this != FOREVER) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375501Hs9
    public boolean isDurationEstimated() {
        if (compareTo(DAYS) >= 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375501Hs9
    public boolean isTimeBased() {
        if (compareTo(DAYS) < 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375501Hs9
    public boolean isSupportedBy(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return interfaceC2375371Hrw.isSupported(this);
    }

    @Override // X.InterfaceC2375501Hs9
    public <R extends InterfaceC2375371Hrw> R addTo(R r, long j) {
        return (R) r.plus(j, this);
    }

    @Override // X.InterfaceC2375501Hs9
    public long between(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375371Hrw interfaceC2375371Hrw2) {
        return interfaceC2375371Hrw.until(interfaceC2375371Hrw2, this);
    }

    ChronoUnit(String str, Duration duration) {
        this.name = str;
        this.duration = duration;
    }
}
