package X;

import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PCB, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PCB {
    public static MultiLinkHybLinkCallScene LIZ(String callSceneStr) {
        Intrinsics.checkNotNullParameter(callSceneStr, "callSceneStr");
        for (MultiLinkHybLinkCallScene multiLinkHybLinkCallScene : MultiLinkHybLinkCallScene.values()) {
            if (Intrinsics.areEqual(multiLinkHybLinkCallScene.getCallSceneType(), callSceneStr)) {
                return multiLinkHybLinkCallScene;
            }
        }
        return MultiLinkHybLinkCallScene.NotDefine;
    }
}
