package com.bytedance.android.livesdk.ktvimpl.ksong.base.view;

import X.C650480PWp;
import Y.AConsumerS102S0100000_15;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KSongAudienceScoreFinishFragment extends AbsKSongScoreFinishFragment {
    public static final C650480PWp Companion = new Object() { // from class: X.0PWp
    };
    public float score;

    @Override // com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/ksong/base/view/KSongAudienceScoreFinishFragment";
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "KSongAudienceScoreFinishFragment";
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment
    public float getScore() {
        return this.score;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment
    public Disposable getDisposable() {
        Disposable disposableSubscribe = Observable.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), 223));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @JvmStatic
    public static final AbsKSongScoreFinishFragment newInstance(float f) {
        Companion.getClass();
        KSongAudienceScoreFinishFragment kSongAudienceScoreFinishFragment = new KSongAudienceScoreFinishFragment();
        kSongAudienceScoreFinishFragment.score = f;
        return kSongAudienceScoreFinishFragment;
    }
}
