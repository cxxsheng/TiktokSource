package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerTypeSkipFilter;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tv8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688070tv8 extends C2Section {
    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i() { // from class: X.0tvo
            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                DuxTextView duxTextView;
                String str;
                String str2;
                boolean z;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                View rootView = getRootView();
                String str3 = null;
                if ((rootView instanceof DuxTextView) && (duxTextView = (DuxTextView) rootView) != null) {
                    ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
                    if (chanFeedVideoStruct != null) {
                        str = chanFeedVideoStruct.type;
                    } else {
                        str = null;
                    }
                    String strRelease = "";
                    if (!Intrinsics.areEqual(str, C1702050uHg.LIZIZ(aweme))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("");
                        sb.append("转卡");
                        strRelease = StringBuilderCache.release(sb);
                    }
                    ChanFeedVideoStruct chanFeedVideoStruct2 = aweme.chanFeedVideo;
                    if (chanFeedVideoStruct2 != null) {
                        str2 = chanFeedVideoStruct2.source;
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.areEqual(str2, "op_config")) {
                        Set set = (Set) MLVideoBannerTypeSkipFilter.LIZIZ.getValue();
                        Map<String, String> map = aweme.mlVideoBannerStruct;
                        if (map != null) {
                            str3 = map.get("spotKey");
                        }
                        if (CollectionsKt___CollectionsKt.contains(set, str3)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append("榜单banner跳过校验");
                            strRelease = StringBuilderCache.release(sb2);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease);
                            sb3.append("实时下发：");
                            if (MLVideoBannerStrategy.LIZ() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            sb3.append(z);
                            strRelease = StringBuilderCache.release(sb3);
                        }
                    }
                    if (strRelease.length() > 0) {
                        duxTextView.setText(strRelease);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, aweme, 0));
                        ViewExtensionsKt.LJIIIIZZ(duxTextView);
                        return;
                    }
                    ViewExtensionsKt.makeGone(duxTextView);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.rightToRight = 0;
        layoutParams.leftToLeft = 0;
        layoutParams.topToTop = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
        duxTextView.setTextColor(ViewExtentionKt.getResToColor(R.color.white));
        duxTextView.setBackgroundColor(ViewExtentionKt.getResToColor(R.color.__res_0x7f06001f));
        c1688390tve.getClass();
        return C1688390tve.LIZ(duxTextView);
    }
}
