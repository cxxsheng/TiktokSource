package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835930xlc implements InterfaceC1835920xlb {
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC1835920xlb
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1835920xlb
    public final String LIZJ() {
        return this.LIZ;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // X.InterfaceC1835920xlb
    public final String LIZ() {
        String strLIZJ = LIZJ();
        int iHashCode = strLIZJ.hashCode();
        if (iHashCode != -1262119358) {
            if (iHashCode != -815136831) {
                if (iHashCode != 54) {
                    if (iHashCode != 55) {
                        switch (iHashCode) {
                            case 50:
                                if (!strLIZJ.equals("2")) {
                                    return "";
                                }
                                return "fans_club";
                            case 51:
                                if (!strLIZJ.equals("3")) {
                                    return "";
                                }
                                return "fans";
                            case 52:
                                if (!strLIZJ.equals("4")) {
                                    return "";
                                }
                                return "stranger";
                            default:
                                return "";
                        }
                    }
                    if (!strLIZJ.equals("7")) {
                        return "";
                    }
                    return "recent_order";
                }
                if (!strLIZJ.equals("6")) {
                    return "";
                }
                return "loyal_fans";
            }
            if (!strLIZJ.equals("key_all")) {
                return "";
            }
            return "all";
        }
        if (!strLIZJ.equals("key_important")) {
            return "";
        }
        return "recommend";
    }

    public C1835930xlc(String tagKey, String showStr) {
        Intrinsics.checkNotNullParameter(tagKey, "tagKey");
        Intrinsics.checkNotNullParameter(showStr, "showStr");
        this.LIZ = tagKey;
        this.LIZIZ = showStr;
    }
}
