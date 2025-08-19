package com.bytedance.android.live.revlink.link.core.service;

import X.AbstractC20975316vs;
import X.C0AKV;
import X.C20889616i3;
import X.C20903116kE;
import X.C20975416vt;
import X.C20975916vy;
import X.C20976216w1;
import X.C20976816w7;
import X.C212671184k;
import X.C212673184m;
import X.C212675184o;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final /* synthetic */ class LayoutChangeManager$attach$1 extends FunctionReferenceImpl implements Function1<ILinkerMessage, Unit> {
    public LayoutChangeManager$attach$1(Object obj) {
        super(1, obj, C20975416vt.class, "onLinkerMessage", "onLinkerMessage(Lcom/bytedance/android/livesdk/link/model/ILinkerMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ILinkerMessage iLinkerMessage) {
        invoke2(iLinkerMessage);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ILinkerMessage p0) {
        IAnchorUpdateLayoutContent anchorUpdateLayoutContent;
        AbstractC20975316vs c20976216w1;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C20975416vt c20975416vt = (C20975416vt) this.receiver;
        c20975416vt.getClass();
        if ((((int) p0.getScene()) != 1 && ((int) p0.getScene()) != 7) || ((int) p0.getType()) != 51 || (anchorUpdateLayoutContent = p0.getAnchorUpdateLayoutContent()) == null) {
            return;
        }
        IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange = (IAnchorUpdateLayoutContent.AnchorLayoutRange) ArraysKt___ArraysKt.getOrNull(IAnchorUpdateLayoutContent.AnchorLayoutRange.values(), anchorUpdateLayoutContent.getAnchorLayoutRange());
        if (anchorLayoutRange == null) {
            anchorLayoutRange = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
        }
        IAnchorUpdateLayoutContent.UpdateAnchorLayoutType updateAnchorLayoutType = (IAnchorUpdateLayoutContent.UpdateAnchorLayoutType) ArraysKt___ArraysKt.getOrNull(IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.values(), anchorUpdateLayoutContent.getUpdateLayoutType());
        if (updateAnchorLayoutType == null) {
            updateAnchorLayoutType = IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown;
        }
        c20975416vt.a.LIZ(new C0AKV(anchorUpdateLayoutContent.getLayoutDetails()), "msg");
        int anchorUILayout = anchorUpdateLayoutContent.getAnchorUILayout();
        if (anchorUILayout == C212675184o.LJ.LIZIZ) {
            if (c20975416vt.c.getScene() == 1) {
                c20976216w1 = C20903116kE.LIZ(c20975416vt);
            } else {
                c20976216w1 = C20976816w7.LJ;
            }
            if (c20976216w1 == null) {
                return;
            }
        } else {
            String str = "";
            if (anchorUILayout == C212671184k.LJ.LIZIZ) {
                String updateUserID = anchorUpdateLayoutContent.getUpdateUserID();
                String receiver = anchorUpdateLayoutContent.getUpdateUserID();
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                String strLIZ = C20889616i3.LIZ(c20975416vt, receiver);
                if (strLIZ != null) {
                    str = strLIZ;
                }
                c20976216w1 = new C20975916vy(updateUserID, str, anchorLayoutRange, updateAnchorLayoutType);
            } else {
                if (anchorUILayout != C212673184m.LJ.LIZIZ) {
                    return;
                }
                String updateUserID2 = anchorUpdateLayoutContent.getUpdateUserID();
                String receiver2 = anchorUpdateLayoutContent.getUpdateUserID();
                Intrinsics.checkNotNullParameter(receiver2, "$receiver");
                String strLIZ2 = C20889616i3.LIZ(c20975416vt, receiver2);
                if (strLIZ2 != null) {
                    str = strLIZ2;
                }
                c20976216w1 = new C20976216w1(updateUserID2, str, anchorLayoutRange, updateAnchorLayoutType);
            }
        }
        c20975416vt.a.LIZLLL(c20976216w1, "ui layout change msg");
    }
}
