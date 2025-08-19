package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.C20523015Cf;
import X.C20864816e3;
import X.C20900316jm;
import X.C20974616vl;
import X.C20974816vn;
import X.C21223317um;
import X.InterfaceC20900516jo;
import com.bytedance.android.livesdk.link.model.ILinkerCloseContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiAudienceLifeControlComponent$attach$1 extends FunctionReferenceImpl implements Function1<ILinkerMessage, Unit> {
    public MultiAudienceLifeControlComponent$attach$1(Object obj) {
        super(1, obj, MultiAudienceLifeControlComponent.class, "onLinkerMessage", "onLinkerMessage(Lcom/bytedance/android/livesdk/link/model/ILinkerMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ILinkerMessage iLinkerMessage) {
        invoke2(iLinkerMessage);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ILinkerMessage p0) {
        C20974816vn c20974816vn;
        C20974616vl c20974616vlLIZ;
        String userIdStr;
        Intrinsics.checkNotNullParameter(p0, "p0");
        MultiAudienceLifeControlComponent multiAudienceLifeControlComponent = (MultiAudienceLifeControlComponent) this.receiver;
        multiAudienceLifeControlComponent.getClass();
        int scene = (int) p0.getScene();
        if (C20864816e3.LIZ()) {
            if (scene != 1 && scene != 7) {
                return;
            }
        } else if (scene != 7) {
            return;
        }
        int type = (int) p0.getType();
        if (type != 2) {
            if (type != 6) {
                if (type == 7) {
                    String strLIZ = C20523015Cf.LIZ(multiAudienceLifeControlComponent);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MultiAudienceLifeControlComponent receive LINKER_LEAVE with userID: ");
                    ILinkerLeaveContentBridge leave = p0.getLeave();
                    if (leave != null) {
                        userIdStr = leave.getUserIdStr();
                    } else {
                        userIdStr = null;
                    }
                    sb.append(userIdStr);
                    sb.append(" and context.roomOwnerID: ");
                    sb.append(multiAudienceLifeControlComponent.a.LLZLL());
                    C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
                    C20900316jm.LJJJJI(multiAudienceLifeControlComponent).LJJIJIL(p0);
                    ILinkerLeaveContentBridge leave2 = p0.getLeave();
                    if (leave2 != null && Intrinsics.areEqual(leave2.getUserIdStr(), multiAudienceLifeControlComponent.a.LLZLL())) {
                        MultiAudienceLifeControlComponent.LIZ(multiAudienceLifeControlComponent, "receive_link_message_7");
                        return;
                    }
                    return;
                }
                return;
            }
            multiAudienceLifeControlComponent.c.al1(p0.getLinkerId());
            InterfaceC20900516jo interfaceC20900516jo = multiAudienceLifeControlComponent.a;
            if (!(interfaceC20900516jo instanceof C20974816vn) || (c20974816vn = (C20974816vn) interfaceC20900516jo) == null || (c20974616vlLIZ = c20974816vn.LIZ()) == null) {
                return;
            }
            c20974616vlLIZ.LJIIZILJ(p0.getLinkerId());
            return;
        }
        if (p0.getLinkerId() != multiAudienceLifeControlComponent.a.getChannelID()) {
            return;
        }
        ILinkerCloseContent close = p0.getClose();
        if (close != null && close.getSource() == 1) {
            C20900316jm.LJIILL(multiAudienceLifeControlComponent).LIZIZ = true;
            if (C20864816e3.LIZ()) {
                return;
            }
        }
        C20900316jm.LJJJJI(multiAudienceLifeControlComponent).LJJIJIIJIL(p0);
        MultiAudienceLifeControlComponent.LIZ(multiAudienceLifeControlComponent, "receive_link_message_2");
    }
}
