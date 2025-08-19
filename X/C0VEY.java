package X;

import Y.AObjectS124S0300000_19;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechParagraph;
import com.ss.android.ugc.aweme.feed.model.search.VideoFullText;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.CenterScrollLayoutManager;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechMiscHelper;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VEY, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VEY extends AbstractC798530VEa<C792840Uwh, VisualSpeechParagraph> {
    public static final /* synthetic */ int j = 0;
    public C792840Uwh g;
    public RecyclerView h;

    @Override // X.AbstractC798530VEa, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/visual_speech/ui/VisualSpeechFullTextFragment";
    }

    @Override // X.AbstractC798530VEa, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisualSpeechFullTextFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        VisualSpeechMiscHelper visualSpeechMiscHelper = VisualSpeechMiscHelper.LIZ;
        Aweme aweme = this.d;
        FragmentActivity activity = getActivity();
        visualSpeechMiscHelper.getClass();
        VisualSpeechMiscHelper.LIZIZ(activity, aweme, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Aweme aweme = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("aweme");
        } else {
            serializable = null;
        }
        if (serializable instanceof Aweme) {
            aweme = (Aweme) serializable;
        }
        this.d = aweme;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        VideoFullText videoFullText;
        List<VisualSpeechParagraph> fullTextParagraph;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0876, viewGroup, false);
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        float specialDipSize = 15.0f;
        if (iLargeFontModeServiceLIZ != null) {
            specialDipSize = iLargeFontModeServiceLIZ.getSpecialDipSize(15.0f);
        }
        this.c = specialDipSize;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3jq_res_0x7f0abfe2);
        if (textView != null) {
            textView.setTextSize(1, this.c);
        }
        this.h = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wrb);
        C792840Uwh c792840Uwh = new C792840Uwh(this);
        this.g = c792840Uwh;
        Aweme aweme = this.d;
        RecyclerView recyclerView = this.h;
        if (aweme != null && (videoFullText = aweme.videoFullText) != null && (fullTextParagraph = videoFullText.getFullTextParagraph()) != null) {
            c792840Uwh.e = aweme;
            if (recyclerView != null) {
                recyclerView.setAdapter(c792840Uwh);
                Context context = recyclerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                recyclerView.setLayoutManager(new CenterScrollLayoutManager(context));
                recyclerView.setAdapter(c792840Uwh);
                ((ArrayList) c792840Uwh.d).clear();
                if (!fullTextParagraph.isEmpty()) {
                    ((ArrayList) c792840Uwh.d).addAll(fullTextParagraph);
                }
            }
            this.f.setValue(-1);
            Observer<C0V3D> observer = this.e;
            if (observer != null) {
                NextLiveData<C0V3D> nextLiveData = C798540VEb.LIZ;
                C798540VEb.LIZ.removeObserver(observer);
            }
            AObjectS124S0300000_19 aObjectS124S0300000_19 = new AObjectS124S0300000_19(aweme, fullTextParagraph, this, 1);
            this.e = aObjectS124S0300000_19;
            C798540VEb.LIZ(null, aObjectS124S0300000_19, true);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
