package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0RuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714970RuO implements Cloneable {
    public final String a;
    public final long b;
    public final long c;
    public int d;
    public String e;

    public static C714970RuO LJIIIZ() {
        return new C714970RuO("0");
    }

    public final int hashCode() {
        return super.hashCode();
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C714970RuO clone() {
        try {
            return (C714970RuO) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VETimeEffectOp{mType='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", mStartTimePoint=");
        sb.append(this.b);
        sb.append(", mEndTimePoint=");
        sb.append(this.c);
        sb.append(", mIndex=");
        sb.append(this.d);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(C714970RuO c714970RuO) {
        if ("0".equals(c714970RuO.a)) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(C714970RuO c714970RuO) {
        if (c714970RuO != null && "2".equals(c714970RuO.a)) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(C714970RuO c714970RuO) {
        if (c714970RuO != null && "3".equals(c714970RuO.a)) {
            return true;
        }
        return false;
    }

    public static boolean LJII(C714970RuO c714970RuO) {
        if (c714970RuO != null && ProfileManager.VERSION.equals(c714970RuO.a)) {
            return true;
        }
        return false;
    }

    public C714970RuO(String str) {
        this.a = str;
        this.b = 0L;
        this.c = 0L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C714970RuO)) {
            return false;
        }
        C714970RuO c714970RuO = (C714970RuO) obj;
        if (this.a.equals(c714970RuO.a) && this.b == c714970RuO.b && this.c == c714970RuO.c && this.d == c714970RuO.d) {
            return true;
        }
        return false;
    }

    public C714970RuO(String str, long j, long j2) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static C714970RuO LJIIIIZZ(long j, long j2, String str) {
        str.getClass();
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    return LJIIIZ();
                }
                break;
            case 49:
                if (str.equals(ProfileManager.VERSION)) {
                    return new C714970RuO(ProfileManager.VERSION);
                }
                break;
            case 50:
                if (str.equals("2")) {
                    return new C714970RuO("2", j, j2);
                }
                break;
            case 51:
                if (str.equals("3")) {
                    return new C714970RuO("3", j, j2);
                }
                break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("op key ");
        sb.append(str);
        sb.append(" is not supported, plz check again.");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
