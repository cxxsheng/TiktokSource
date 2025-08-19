package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687400tu3 extends C2Section {
    public final C2021707pE i;

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i() { // from class: X.096q
            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                AlbumInfoStruct albumInfoStruct;
                String str;
                TextView textView;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str = albumInfoStruct.score) != null && str.length() != 0 && Float.parseFloat(str) >= 8.0f) {
                    View rootView = getRootView();
                    if (rootView != null) {
                        ViewExtensionsKt.LJIIIIZZ(rootView);
                    }
                    View rootView2 = getRootView();
                    if ((rootView2 instanceof AppCompatTextView) && (textView = (TextView) rootView2) != null) {
                        textView.setText(str);
                        return;
                    }
                    return;
                }
                View rootView3 = getRootView();
                if (rootView3 == null) {
                    return;
                }
                ViewExtensionsKt.makeGone(rootView3);
            }
        });
    }

    public C1687400tu3(C2021707pE scoreConfig) {
        Intrinsics.checkNotNullParameter(scoreConfig, "scoreConfig");
        this.i = scoreConfig;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Typeface font;
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setId(R.id.c5__res_0x7f0a1896);
        SceneContextHookUtil.setViewInvokePoint(appCompatTextView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.score.ScoreSection.generateSectionView()");
        appCompatTextView.setTextSize(this.i.LIZ);
        try {
            font = ResourcesCompat.getFont(context, R.font.__res_0x7f090000);
            if (font == null) {
                font = Typeface.DEFAULT;
            }
            Intrinsics.checkNotNull(font);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.ut.UIUtilsKt", "gfon", "java/lang/Exception", ProfileManager.VERSION);
            font = Typeface.DEFAULT;
            Intrinsics.checkNotNull(font);
        }
        appCompatTextView.setTypeface(font);
        appCompatTextView.setTextColor(ViewExtentionKt.getResToColor(R.color.__res_0x7f060111));
        appCompatTextView.setShadowLayer(2.0f, 0.0f, 0.0f, R.color.__res_0x7f0613f3);
        c1688390tve.getClass();
        return C1688390tve.LIZ(appCompatTextView);
    }
}
