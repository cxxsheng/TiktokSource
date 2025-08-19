package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS6S0400000_9;
import Y.AObjectS83S0200000_28;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget;
import com.ss.android.ugc.aweme.commercialize.LegacyCommercializeServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.MediaSourceButtonStruct;
import com.ss.android.ugc.aweme.discover.model.RelatedMediaSourceStruct;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1331170kdU extends CommonWidget {
    public final MutableLiveData<Unit> l;

    @Override // X.AbstractC1330370kcC
    public int LJIILLIIL() {
        return R.layout.__res_0x7f0d0651;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1331170kdU(MutableLiveData<Unit> listener) {
        super(0);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l = listener;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJIJI().j.observe(getLifecycleOwner(), new AObjectS83S0200000_28(view, this, 7));
    }

    public static void LJJIFFI(TextView textView) {
        try {
            textView.setTypeface(Typeface.createFromAsset(UGFileUtilsKt.getContext().getApplicationContext().getAssets(), "fonts/ByteNumber-Bold.ttf"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cha2.ui.he.w.med32", "senum1typ", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void LJIJJLI(Challenge challenge) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        if (!TextUtils.isEmpty(challenge.getBillBoardUrl()) && !TextUtils.isEmpty(challenge.getBillBoardName()) && challenge.getBillBoardRank() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.qok).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.qok), new ACListenerS16S0200000_2(this, challenge, 338));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._224_res_0x7f0abca0)).setText(challenge.getBillBoardName());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._223_res_0x7f0abc9f)).setText(String.valueOf(challenge.getBillBoardRank()));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.qok).setVisibility(8);
        }
        RelatedMediaSourceStruct mediaSource = challenge.getMediaSource();
        if (mediaSource != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.qom)).setText(mediaSource.getReadMore());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.c3g)).setText(mediaSource.getTitle());
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.qm__res_0x7f0a6e6e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 339));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.rlo);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS6S0400000_9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this, challenge, mediaSource, 1));
        }
    }

    public final void LJJ(Challenge challenge, String schema) {
        String string;
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "long_video_media", false, 2, (Object) null)) {
            string = Uri.parse(schema).buildUpon().appendQueryParameter("from_tag_id", challenge.getCid()).appendQueryParameter("previous_page", "challenge").appendQueryParameter("enter_from", "related_video_page").appendQueryParameter("enter_method", "ysz_detail_card").appendQueryParameter("type", C1331180kdV.LIZ(challenge)).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = schema;
        }
        C2249061Cth.LIZLLL();
        if (!C2249061Cth.LJFF.LJI(ViewUtils.getActivity(this.c), string)) {
            LegacyCommercializeServiceImpl.LIZ().LJIIIZ().startAdsAppActivity(this.a, schema, null);
        }
    }

    public final void LJJI(Challenge challenge, String eventName, boolean z) {
        String aid;
        MediaSourceButtonStruct button;
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        RelatedMediaSourceStruct mediaSource = challenge.getMediaSource();
        if (mediaSource != null && (button = mediaSource.getButton()) != null) {
            aid = button.getAid();
        } else {
            aid = null;
        }
        String awemeId = LJIJI().b.getAwemeId();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag_id", challenge.getCid());
        eventMapBuilderNewBuilder.appendParam("enter_from", "challenge");
        eventMapBuilderNewBuilder.appendParam("challenge_id", challenge.getCid());
        eventMapBuilderNewBuilder.appendParam("challenge_name", challenge.getChallengeName());
        eventMapBuilderNewBuilder.appendParam("aid", aid);
        eventMapBuilderNewBuilder.appendParam("gid", awemeId);
        if (z) {
            eventMapBuilderNewBuilder.appendParam("enter_method", "tag_page");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.header.widget.MediaWidget", "com.ss.android.ugc.aweme.challenge.ui.header.widget.MediaWidget", "sendClickEvent", "(Lcom/ss/android/ugc/aweme/discover/model/Challenge;Ljava/lang/String;Z)V", "0");
    }
}
