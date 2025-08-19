package X;

/* renamed from: X.0ix0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266390ix0 {
    public static String LIZ(long j) {
        long j2 = j * 1024;
        return j2 > 25769803776L ? "(24GB - MAX)" : j2 > 21474836480L ? "(20GB - 24GB]" : j2 > 17179869184L ? "(16GB - 20GB]" : j2 > 12884901888L ? "(12GB - 16GB]" : j2 > 10737418240L ? "(10GB - 12GB]" : j2 > 9663676416L ? "(9GB - 10GB]" : j2 > 8589934592L ? "(8GB - 9GB]" : j2 > 7516192768L ? "(7GB - 8GB]" : j2 > 6442450944L ? "(6GB - 7GB]" : j2 > 5368709120L ? "(5GB - 6GB]" : j2 > 4294967296L ? "(4GB - 5GB]" : "[0GB - 4GB]";
    }

    public static String LIZIZ(long j, boolean z) {
        float f = j * 1024;
        float f2 = z ? 4294967296L : 3221225472L;
        return f > 0.95f * f2 ? "(95% - 100%]" : f > 0.9f * f2 ? "(90% - 95%]" : f > 0.85f * f2 ? "(85% - 90%]" : f > 0.8f * f2 ? "(80% - 85%]" : f > 0.7f * f2 ? "(70% - 80%]" : f > 0.6f * f2 ? "(60% - 70%]" : f > f2 * 0.5f ? "(50% - 60%]" : "[0% - 50%]";
    }
}
