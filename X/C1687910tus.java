package X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.AbsSeekBar;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.RecallReasonStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tus, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687910tus extends C2Section {
    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        if (IPadUIService.LIZ.getInstance().LJ().LIZ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i() { // from class: X.0tuq
                public AppCompatSeekBar a;

                @Override // X.AbstractC2204171B8i
                public final void onBindData(Aweme aweme) {
                    RecallReasonStruct recallReasonStruct;
                    KeyEvent.Callback callbackInflate;
                    ViewStub viewStub;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
                    if (chanFeedVideoStruct != null && (recallReasonStruct = chanFeedVideoStruct.recallReason) != null && ((int) recallReasonStruct.playProgress) > 0) {
                        if (this.a == null) {
                            View rootView = getRootView();
                            AppCompatSeekBar appCompatSeekBar = null;
                            if ((rootView instanceof ViewStub) && (viewStub = (ViewStub) rootView) != null) {
                                callbackInflate = viewStub.inflate();
                            } else {
                                callbackInflate = null;
                            }
                            if (callbackInflate instanceof AppCompatSeekBar) {
                                appCompatSeekBar = (AppCompatSeekBar) callbackInflate;
                            }
                            this.a = appCompatSeekBar;
                        }
                        Video video = aweme.getVideo();
                        if (video != null) {
                            int duration = video.getDuration();
                            AppCompatSeekBar appCompatSeekBar2 = this.a;
                            if (appCompatSeekBar2 != null) {
                                appCompatSeekBar2.setMax(duration);
                                appCompatSeekBar2.setProgress((int) C1688510tvq.LIZ(aweme));
                                ViewExtensionsKt.LJIIIIZZ(appCompatSeekBar2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    View rootView2 = getRootView();
                    if (rootView2 != null) {
                        ViewExtensionsKt.makeGone(rootView2);
                    }
                }
            });
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i() { // from class: X.0tur
            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                RecallReasonStruct recallReasonStruct;
                AbsSeekBar absSeekBar;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
                if (chanFeedVideoStruct != null && (recallReasonStruct = chanFeedVideoStruct.recallReason) != null && ((int) recallReasonStruct.playProgress) > 0) {
                    Video video = aweme.getVideo();
                    if (video != null) {
                        int duration = video.getDuration();
                        View rootView = getRootView();
                        if ((rootView instanceof AppCompatSeekBar) && (absSeekBar = (AbsSeekBar) rootView) != null) {
                            absSeekBar.setMax(duration);
                            absSeekBar.setProgress((int) C1688510tvq.LIZ(aweme));
                            ViewExtensionsKt.LJIIIIZZ(absSeekBar);
                            return;
                        }
                        return;
                    }
                    return;
                }
                View rootView2 = getRootView();
                if (rootView2 != null) {
                    ViewExtensionsKt.makeGone(rootView2);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(final Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        if (IPadUIService.LIZ.getInstance().LJ().LIZ()) {
            C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
            final ViewStub viewStub = new ViewStub(context);
            viewStub.setInflatedId(R.id.c5v);
            viewStub.setLayoutResource(R.layout.__res_0x7f0d0260);
            viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.0WkU
                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub2, View view) {
                    AbsSeekBar absSeekBar;
                    if ((view instanceof AppCompatSeekBar) && (absSeekBar = (AbsSeekBar) view) != null) {
                        Context context2 = context;
                        ViewStub viewStub3 = viewStub;
                        absSeekBar.setThumb(null);
                        absSeekBar.setEnabled(false);
                        absSeekBar.setProgressDrawable(ContextCompat.getDrawable(context2, R.drawable.__res_0x7f0848e8));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        viewStub3.setPadding(0, 0, 0, 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(absSeekBar, layoutParams);
                    }
                }
            });
            c1688390tve.getClass();
            return C1688390tve.LIZ(viewStub);
        }
        C1688390tve c1688390tve2 = InterfaceC1688400tvf.LIZIZ;
        AppCompatSeekBar appCompatSeekBar = new AppCompatSeekBar(context);
        appCompatSeekBar.setId(R.id.c5v);
        SceneContextHookUtil.setViewInvokePoint(appCompatSeekBar, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.recallreason.ProgressBarSection.generateSectionView()");
        appCompatSeekBar.setThumb(null);
        appCompatSeekBar.setEnabled(false);
        appCompatSeekBar.setProgressDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0848e8));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        appCompatSeekBar.setPadding(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatSeekBar, marginLayoutParams);
        c1688390tve2.getClass();
        return C1688390tve.LIZ(appCompatSeekBar);
    }
}
