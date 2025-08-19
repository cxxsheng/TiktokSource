package com.bytedance.android.live.revlink.impl.multianchor.pk.pklaunch.presenter;

import X.AnonymousClass1731;
import X.C06GX;
import X.C1486800ogV;
import X.C15979067i;
import X.C20901916k2;
import X.C20912616ll;
import X.C210076172p;
import X.C210077172q;
import X.C21198317qk;
import X.C2481609hD;
import X.InterfaceC15980067j;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import Y.AConsumerS130S0100000_43;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.link.model.ILinkerChangeMultiPkTabOrTeamInfoContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IMultiPKModeInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiPkLaunchPresenter extends C06GX<AnonymousClass1731> {
    public final InterfaceC1641580si9 b;
    public final CompositeDisposable c;

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        this.c.clear();
    }

    public MultiPkLaunchPresenter() {
        InterfaceC15980067j.LJJLIL.getClass();
        this.b = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.c = new CompositeDisposable();
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.multianchor.pk.pklaunch.presenter.MultiPkLaunchPresenter$attachView$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, MultiPkLaunchPresenter.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            String strLIZIZ;
            Intrinsics.checkNotNullParameter(p0, "p0");
            this.receiver.getClass();
            if (p0 instanceof ILinkerMessageBridge) {
                ILinkerMessage iLinkerMessage = (ILinkerMessage) ((ILinkerMessageBridge) p0).castTo(ILinkerMessage.class);
                if (((int) iLinkerMessage.getType()) == 42) {
                    C20912616ll c20912616llLJJIJL = C20901916k2.LJJIJL();
                    if (c20912616llLJJIJL != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("msg_id", String.valueOf(iLinkerMessage.getMessageId()));
                        ILinkerChangeMultiPkTabOrTeamInfoContent linkerChangeMultiPkTeamInfoContent = iLinkerMessage.getLinkerChangeMultiPkTeamInfoContent();
                        if (linkerChangeMultiPkTeamInfoContent != null) {
                            IMultiPKModeInfo multiPKModeInfo = linkerChangeMultiPkTeamInfoContent.getMultiPKModeInfo();
                            String str = "";
                            if (multiPKModeInfo == null || (strLIZIZ = C210077172q.LIZIZ(multiPKModeInfo)) == null) {
                                strLIZIZ = "";
                            }
                            linkedHashMap.put("pk_mode_info", strLIZIZ);
                            String toast = linkerChangeMultiPkTeamInfoContent.getToast();
                            if (toast != null) {
                                str = toast;
                            }
                            linkedHashMap.put("toast", str);
                        }
                        C20912616ll.LJJI(c20912616llLJJIJL, "receive_multi_pk_mode_change_msg", linkedHashMap, null, 12);
                    }
                    ILinkerChangeMultiPkTabOrTeamInfoContent linkerChangeMultiPkTeamInfoContent2 = iLinkerMessage.getLinkerChangeMultiPkTeamInfoContent();
                    if (linkerChangeMultiPkTeamInfoContent2 != null && linkerChangeMultiPkTeamInfoContent2.getMultiPKModeInfo() != null) {
                        String toast2 = linkerChangeMultiPkTeamInfoContent2.getToast();
                        C210076172p c210076172pLJJI = C20901916k2.LJJI();
                        if (c210076172pLJJI != null) {
                            c210076172pLJJI.al1(linkerChangeMultiPkTeamInfoContent2.getMultiPKModeInfo(), toast2, "changeMsg");
                        }
                        if (!TextUtils.isEmpty(toast2)) {
                            C21198317qk.LIZIZ(toast2, 0);
                        }
                    }
                }
            }
        }
    }

    @Override // X.C06GX
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(AnonymousClass1731 anonymousClass1731) {
        Disposable disposableSubscribe;
        super.attachView(anonymousClass1731);
        InterfaceC1641580si9 interfaceC1641580si9 = this.b;
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1641580si9.i91(C2481609hD.LIZJ, false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 27))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.c);
            }
        }
    }
}
