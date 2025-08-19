package com.bytedance.android.livesdk.ktvimpl.ksong.base.view;

import X.C1621630sBy;
import X.C298780Bgf;
import X.C668970Q5s;
import android.app.Dialog;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.config.LiveKtvScoreLevelConfig;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public abstract class AbsKSongScoreFinishFragment extends LiveDialogFragment {
    public Disposable disposable;
    public TextView ktvFinishTv;
    public HSImageView ktvLevelIv;

    public abstract Disposable getDisposable();

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/ksong/base/view/AbsKSongScoreFinishFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsKSongScoreFinishFragment";
    }

    public float getScore() {
        return 0.0f;
    }

    public void logLevel(String str) {
    }

    public final TextView getKtvFinishTv() {
        return this.ktvFinishTv;
    }

    public AbsKSongScoreFinishFragment() {
        setNoTitleAndCancelOutside(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public void initViews() {
        Pair pair;
        String str;
        float score = getScore();
        Map<String, Integer> map = C298780Bgf.LIZ;
        String str2 = null;
        Iterator it = ((List) C668970Q5s.LLLLJI.getValue(null, C668970Q5s.LIZ[187])).iterator();
        while (true) {
            if (it.hasNext()) {
                LiveKtvScoreLevelConfig liveKtvScoreLevelConfig = (LiveKtvScoreLevelConfig) it.next();
                if (score <= liveKtvScoreLevelConfig.getMax() && score >= liveKtvScoreLevelConfig.getMin()) {
                    pair = TuplesKt.to(liveKtvScoreLevelConfig.getName(), liveKtvScoreLevelConfig.getUrl());
                    break;
                }
            } else {
                pair = null;
                break;
            }
        }
        HSImageView hSImageView = this.ktvLevelIv;
        if (hSImageView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            if (pair == null || (str = (String) pair.getSecond()) == null) {
                str = "";
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(str));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        this.disposable = getDisposable();
        if (pair != null) {
            str2 = (String) pair.getFirst();
        }
        logLevel(str2);
    }

    public final void setKtvFinishTv(TextView textView) {
        this.ktvFinishTv = textView;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bf1);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(48);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = C1621630sBy.LJJI();
            attributes.height = C1621630sBy.LJJI();
            attributes.y = C1621630sBy.LIZJ(167.0f) - C1621630sBy.LJJII();
            window.setAttributes(attributes);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39e8, viewGroup, false);
        this.ktvLevelIv = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n0u);
        this.ktvFinishTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nz5);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
