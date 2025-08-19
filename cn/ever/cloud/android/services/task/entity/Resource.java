package cn.ever.cloud.android.services.task.entity;

import cn.ever.cloud.utils.LogHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class Resource {
    public static final Companion Companion = new Companion();
    public int cpu;

    /* renamed from: io, reason: collision with root package name */
    public IO f5109io;

    public static final class IO {
        public static final Companion Companion = new Companion();
        public int down;
        public int up;

        public final int getDown() {
            return this.down;
        }

        public final int getUp() {
            return this.up;
        }

        public static final class Companion {
            public final IO zero() {
                return new IO(0, 0);
            }
        }

        public final boolean isZero() {
            if (this.up == 0 && this.down == 0) {
                return true;
            }
            return false;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IO(up=");
            sb.append(this.up);
            sb.append(", down=");
            sb.append(this.down);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final IO add(IO other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return new IO(this.up + other.up, this.down + other.down);
        }

        public final boolean gte(IO other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (this.up >= other.up && this.down >= other.down) {
                return true;
            }
            return false;
        }

        public final IO subtract(IO other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return new IO(this.up - other.up, this.down - other.down);
        }

        public IO(int i, int i2) {
            this.up = i;
            this.down = i2;
        }
    }

    public final int getCpu() {
        return this.cpu;
    }

    public final IO getIo() {
        return this.f5109io;
    }

    public static final class Companion {
        public final Resource zero() {
            return new Resource(IO.Companion.zero(), 0);
        }

        public final Resource ioDown(int i) {
            return io(0, i);
        }

        public final Resource ioUp(int i) {
            return io(i, 0);
        }

        public final Resource cpu(int i) {
            return new Resource(IO.Companion.zero(), i);
        }

        public final Resource io(int i, int i2) {
            return new Resource(new IO(i, i2), 0);
        }
    }

    public final boolean isZero() {
        if (this.f5109io.isZero() && this.cpu == 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Resource(io=");
        sb.append(this.f5109io);
        sb.append(", cpu=");
        sb.append(this.cpu);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Resource add(Resource other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new Resource(this.f5109io.add(other.f5109io), this.cpu + other.cpu);
    }

    public final boolean gte(Resource other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.f5109io.gte(other.f5109io) && this.cpu >= other.cpu) {
            return true;
        }
        return false;
    }

    public final Resource subtract(Resource other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (gte(other)) {
            return new Resource(this.f5109io.subtract(other.f5109io), this.cpu - other.cpu);
        }
        LogHelper.INSTANCE.e("TaskResource", "bad operation");
        return Companion.zero();
    }

    public Resource(IO io2, int i) {
        Intrinsics.checkNotNullParameter(io2, "io");
        this.f5109io = io2;
        this.cpu = i;
    }
}
