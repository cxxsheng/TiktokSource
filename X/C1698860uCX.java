package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uCX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698860uCX extends AbstractC2261431DWo {
    public C1693150u3K LIZJ;
    public DuxTextView LIZLLL;

    @Override // X.C1DY5
    public final boolean LJJLIIIJILLIZJL(boolean z, boolean z2, Aweme aweme, int i, C1DXQ awemeViewHolder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeViewHolder, "awemeViewHolder");
        return false;
    }

    @Override // X.C1DY5
    public final boolean isVisible() {
        return ViewUtils.LJI(this.LIZLLL);
    }

    @Override // X.C1DY5
    public final String LJJLIIIIJ() {
        DuxTextView duxTextView;
        CharSequence text;
        if (!isVisible() || (duxTextView = this.LIZLLL) == null || (text = duxTextView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.LIZ(itemView);
        this.LIZ = itemView.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2jp_res_0x7f0ab991);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJ(Aweme aweme, boolean z) {
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        DuxTextView duxTextView2 = this.LIZLLL;
        if (duxTextView2 != null) {
            ViewExtensionsKt.makeGone(duxTextView2);
        }
        if (!aweme.isNoRightAndShouldTell() || !C16EO.LJJJJJL(aweme) || z) {
            return false;
        }
        if (this.LIZLLL == null) {
            C1693150u3K c1693150u3K = this.LIZJ;
            if (c1693150u3K != null) {
                duxTextView = (DuxTextView) c1693150u3K.LIZ(R.id._10b_res_0x7f0ab5e6);
            } else {
                duxTextView = null;
            }
            this.LIZLLL = duxTextView;
        }
        DuxTextView duxTextView3 = this.LIZLLL;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(0);
        }
        DuxTextView duxTextView4 = this.LIZLLL;
        if (duxTextView4 != null) {
            duxTextView4.setText(R.string.__res_0x7f116f34);
        }
        if (aweme.getMusic() != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            Music music = aweme.getMusic();
            Intrinsics.checkNotNull(music);
            eventMapBuilderNewBuilder.appendParam("music_id", music.getMid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.authorUserId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("infringment_hint_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.lefttop.MuteLabel", "com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.lefttop.MuteLabel", "bind", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;)Z", "0");
            return true;
        }
        return true;
    }
}
