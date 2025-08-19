package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924110a2w {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static InterfaceC924160a31 LIZ(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        switch (label.hashCode()) {
            case -1062450504:
                if (label.equals("live_resource_preview_hot_comment_anim")) {
                    return C924100a2v.LIZ;
                }
                break;
            case -985678925:
                if (label.equals("live_resource_preview_extend_area_anim")) {
                    return C923940a2f.LIZ;
                }
                break;
            case -74762393:
                if (label.equals("live_resource_preview_behavior")) {
                    return C923670a2E.LIZ;
                }
                break;
            case 944722249:
                if (label.equals("live_resource_preview_guide_anim")) {
                    return C924140a2z.LIZ;
                }
                break;
            case 1400707799:
                if (label.equals("live_resource_preview_bottom_extend_anim")) {
                    return C924130a2y.LIZ;
                }
                break;
        }
        return new InterfaceC924160a31() { // from class: X.0a2x
            @Override // X.InterfaceC924160a31
            public final void LIZ(Map<String, ? extends Object> property) {
                Intrinsics.checkNotNullParameter(property, "property");
            }

            @Override // X.InterfaceC924160a31
            public final boolean onLevelChange(int i) {
                return false;
            }
        };
    }
}
