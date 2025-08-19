package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C20900316jm;
import X.InterfaceC20912116lg;
import X.InterfaceC20971716vI;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceMuteComponent$attach$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public DoubleAudienceMuteComponent$attach$1(Object obj) {
        super(1, obj, DoubleAudienceMuteComponent.class, "onPKMuteAudio", "onPKMuteAudio(Ljava/lang/Boolean;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        String str;
        DoubleAudienceMuteComponent doubleAudienceMuteComponent = (DoubleAudienceMuteComponent) this.receiver;
        doubleAudienceMuteComponent.getClass();
        if (bool != null) {
            bool.booleanValue();
            doubleAudienceMuteComponent.c = bool.booleanValue();
            InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(doubleAudienceMuteComponent);
            if (interfaceC20912116lgLJJL != null && interfaceC20912116lgLJJL.OJ0(doubleAudienceMuteComponent.LIZ())) {
                str = "2";
            } else if (bool.booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            InterfaceC20971716vI interfaceC20971716vILJJLIIIJ = C20900316jm.LJJLIIIJ(doubleAudienceMuteComponent);
            if (interfaceC20971716vILJJLIIIJ != null) {
                interfaceC20971716vILJJLIIIJ.LIZ("double_mute_status", str);
            }
        }
    }
}
