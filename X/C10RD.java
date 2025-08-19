package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileTabLongPressPanelExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.services.scheduledpublish.ScheduledPublishShowLocationExperiment;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10RD, reason: invalid class name */
/* loaded from: classes33.dex */
public class C10RD extends C1DXP {
    public final DmtTextView L0;
    public String P0;
    public String V0;

    @Override // X.C1DXP
    public final boolean t2() {
        return ProfileTabLongPressPanelExp.LIZ();
    }

    static {
        Intrinsics.checkNotNullExpressionValue(AppContextManager.INSTANCE.getApplicationContext().getResources().getStringArray(R.array.__res_0x7f03003a), "getStringArray(...)");
    }

    @Override // X.C1DXP
    public final void D2(String str) {
        this.f4711Y = str;
        this.V0 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1DXP
    public final void x2(View view) {
        String authorUid;
        super.x2(view);
        T t2 = this.a;
        if (t2 == 0) {
            authorUid = "";
        } else {
            authorUid = ((Aweme) t2).getAuthorUid();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.V0);
        eventMapBuilderNewBuilder.appendParam("group_id", C21629519e6.LJFF((Aweme) this.a));
        eventMapBuilderNewBuilder.appendParam("tab_name", "privacy_album");
        eventMapBuilderNewBuilder.appendParam("coverlabel_title", "");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_client_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.adapter.PrivateAwemeViewHolder", "com.ss.android.ugc.aweme.profile.adapter.PrivateAwemeViewHolder", "handleNormalClick", "(Landroid/view/View;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10RD(View view, String eventLabel, InterfaceC1477705jg clickListener) {
        super(view, eventLabel, clickListener);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_l_res_0x7f0a5fb1);
        this.L0 = dmtTextView;
        if (dmtTextView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            dmtTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        }
    }

    @Override // X.C1DXP
    public final void p2(Aweme aweme, int i, boolean z, String str, boolean z2, int i2) {
        long createTime;
        VideoControl videoControl;
        super.p2(aweme, i, z, str, z2, i2);
        this.P0 = null;
        if (!(!(this instanceof C10RE))) {
            this.L0.setVisibility(8);
        } else {
            if (aweme != null) {
                createTime = aweme.getCreateTime();
            } else {
                createTime = 0;
            }
            Calendar calendar = Calendar.getInstance();
            String strValueOf = String.valueOf(calendar.get(1));
            calendar.setTimeInMillis(TimeUnit.SECONDS.toMillis(createTime));
            String strValueOf2 = String.valueOf(calendar.get(1));
            this.L0.setVisibility(0);
            if (Intrinsics.areEqual(strValueOf, strValueOf2)) {
                DmtTextView dmtTextView = this.L0;
                String string = this.itemView.getContext().getString(R.string.__res_0x7f116d4b);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str2 = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(calendar.get(2) + 1), String.valueOf(calendar.get(5))}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                this.P0 = str2;
                dmtTextView.setText(str2);
            } else {
                DmtTextView dmtTextView2 = this.L0;
                String string2 = this.itemView.getContext().getString(R.string.__res_0x7f116cbc);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str3 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(calendar.get(1)), String.valueOf(calendar.get(2) + 1), String.valueOf(calendar.get(5))}, 3));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                this.P0 = str3;
                dmtTextView2.setText(str3);
            }
        }
        this.f4713t.setVisibility(8);
        this.u.setVisibility(8);
        this.x.setVisibility(8);
        this.z.setVisibility(8);
        this.A.setVisibility(8);
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null) {
            int i3 = videoControl.timerStatus;
            String string3 = this.h.getString(R.string.__res_0x7f110acb);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            if (i3 == 0 && Intrinsics.areEqual(string3, this.r.getText().toString()) && ScheduledPublishShowLocationExperiment.INSTANCE.enableShow()) {
                IMExtKt.LJI(this.L0);
                IMExtKt.LJJ(this.f4713t);
                ViewGroup mVideoInfoContainer = this.f4713t;
                Intrinsics.checkNotNullExpressionValue(mVideoInfoContainer, "mVideoInfoContainer");
                Iterator<View> it = new C02W2(mVideoInfoContainer).iterator();
                while (it.hasNext()) {
                    it.next().setVisibility(8);
                }
                IMExtKt.LJJ(this.r);
            }
        }
        LongPressLayout longPressLayout = this.H0;
        if (longPressLayout != null && this.P0 != null && aweme != null) {
            CharSequence contentDescription = longPressLayout.getContentDescription();
            if (contentDescription == null || contentDescription.length() <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("视频，");
                sb.append(aweme.getDesc());
                sb.append((char) 65292);
                sb.append(this.f4710X);
                contentDescription = StringBuilderCache.release(sb);
            }
            LongPressLayout longPressLayout2 = this.H0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) contentDescription);
            sb2.append((char) 65292);
            sb2.append(this.P0);
            longPressLayout2.setContentDescription(StringBuilderCache.release(sb2));
        }
    }
}
