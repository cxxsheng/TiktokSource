package X;

import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitSwitchAvatarView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0GWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421070GWg {
    public LoraMultiPortraitSwitchAvatarView LIZ;
    public ImageView LIZIZ;

    public static boolean LIZIZ(int i) {
        if (i != InspirationMaterialType.Effect.getType() && i != InspirationMaterialType.AigcEffect.getType()) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(int i) {
        if (i != InspirationMaterialType.ImageTemplate.getType() && i != InspirationMaterialType.VideoTemplatePixel.getType() && i != InspirationMaterialType.VideoTemplateXingTu.getType() && i != InspirationMaterialType.VideoTemplateVimo.getType() && i != InspirationMaterialType.UlikeTemplate.getType() && i != InspirationMaterialType.UlikeVimoTemplate.getType()) {
            return false;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        AiPortraitUserModelStruct modelInfoImpl;
        List<AiPortraitModelStruct> modelListImpl;
        AiPortraitModelStruct aiPortraitModelStructLJ;
        UrlStruct coverImpl;
        UrlStruct coverImpl2;
        Intrinsics.checkNotNullParameter(event, "event");
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoraMultiPortraitChangeEvent eventType is ");
        sb.append(event.LIZ);
        C1G59.LJIILJJIL(c0gik, "RecordInspireTopPresenterLogic", StringBuilderCache.release(sb));
        List<String> urlListImpl = null;
        if (event instanceof C0GOI) {
            LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView = this.LIZ;
            if (loraMultiPortraitSwitchAvatarView != null) {
                AiPortraitModelStruct aiPortraitModelStruct = ((C0GOI) event).LIZIZ;
                if (aiPortraitModelStruct != null && (coverImpl2 = aiPortraitModelStruct.getCoverImpl()) != null) {
                    urlListImpl = coverImpl2.getUrlListImpl();
                }
                loraMultiPortraitSwitchAvatarView.LIZ(urlListImpl);
                return;
            }
            return;
        }
        if (!(event instanceof C417570GIu)) {
            return;
        }
        C417570GIu c417570GIu = (C417570GIu) event;
        AiPortraitModelListResponse aiPortraitModelListResponse = c417570GIu.LIZIZ;
        if (aiPortraitModelListResponse != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null && C1748690vUu.LIZIZ(modelListImpl)) {
            AiPortraitModelListResponse aiPortraitModelListResponse2 = c417570GIu.LIZIZ;
            if (aiPortraitModelListResponse2 != null && (aiPortraitModelStructLJ = C0GHO.LJ(aiPortraitModelListResponse2)) != null && (coverImpl = aiPortraitModelStructLJ.getCoverImpl()) != null) {
                urlListImpl = coverImpl.getUrlListImpl();
            }
            LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView2 = this.LIZ;
            if (loraMultiPortraitSwitchAvatarView2 != null) {
                loraMultiPortraitSwitchAvatarView2.setVisibility(0);
            }
            LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView3 = this.LIZ;
            if (loraMultiPortraitSwitchAvatarView3 != null) {
                loraMultiPortraitSwitchAvatarView3.LIZ(urlListImpl);
            }
            LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView4 = this.LIZ;
            if (loraMultiPortraitSwitchAvatarView4 == null) {
                return;
            }
            loraMultiPortraitSwitchAvatarView4.setPortraitResp(c417570GIu.LIZIZ);
            return;
        }
        LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView5 = this.LIZ;
        if (loraMultiPortraitSwitchAvatarView5 == null) {
            return;
        }
        loraMultiPortraitSwitchAvatarView5.setVisibility(8);
    }

    public static final void LIZ(View view, Function0<Boolean> function0, final Function0<Unit> function02) {
        if (function0.invoke().booleanValue()) {
            view.setVisibility(0);
            view.setEnabled(true);
        } else {
            view.setVisibility(8);
            view.setEnabled(false);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new DebounceOnClickListener() { // from class: X.0GWh
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                function02.invoke();
            }
        });
    }
}
