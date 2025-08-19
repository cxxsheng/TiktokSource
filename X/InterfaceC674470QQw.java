package X;

import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUICamera;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreview;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublish;

/* renamed from: X.0QQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC674470QQw {
    IFlowControlUIEditor LIZ(String str);

    IFlowControlUIPreview LIZIZ(String str);

    void LIZJ(String str);

    IFlowControlService LIZLLL(String str);

    IFlowControlUICamera LJ(String str);

    void LJFF(String str);

    void LJI(String str, FlowPage flowPage, String str2, boolean z, int i, IFlowResult iFlowResult, String str3);

    void LJII(String str);

    void LJIIIIZZ(IFlowControlUIPreview iFlowControlUIPreview);

    boolean LJIIIZ(FlowControl flowControl);

    void LJIIJ(IFlowControlUIEditor iFlowControlUIEditor);

    IFlowControlUIPublish LJIIJJI(String str);

    void LJIIL(String str);

    void LJIILIIL(IFlowControlUIPublish iFlowControlUIPublish);

    void registerFlowControlCallback(IFlowResultCallback iFlowResultCallback);

    void registerFlowControlService(IFlowControlService iFlowControlService);

    void unRegisterFlowControlCallback(String str);
}
