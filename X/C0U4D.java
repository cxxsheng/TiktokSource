package X;

import Y.ACListenerS10S0201000_18;
import Y.ATListenerS624S0100000_18;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.HotSpotInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0U4D, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U4D extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C0U4F> a;
    public final Context b;
    public final C0U32 c;
    public final HashTagMobHelper d;
    public final int e;
    public final Boolean f;
    public String g;
    public final EditReportModel h;
    public final String i;
    public final boolean j;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.get(i).LIZIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        try {
            LLLLL(i, viewHolder);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.has4.has5", "obivhol", "java/lang/NullPointerException", ProfileManager.VERSION);
            CreativeMonitorExperiment.LJIIJJI("search_exception_bandage_report", new JSONObject());
            CreativeMonitorExperiment.LJ("search_exception_bandage_report");
        }
    }

    public final void LLLLJI(int i, C0U4F c0u4f) {
        HashTagMobHelper hashTagMobHelper = this.d;
        if (hashTagMobHelper != null) {
            hashTagMobHelper.hl1(c0u4f, Integer.valueOf(i), this.h, Integer.valueOf(this.e));
            if (TextUtils.equals(c0u4f.LJII, "search")) {
                this.d.kl1(c0u4f, Integer.valueOf(i));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2;
        if (i != 2) {
            final C1045303w8 c1045303w8 = new C1045303w8(this.b, this.f);
            return new C0U4H<C1045303w8>(c1045303w8) { // from class: X.0U4I
            };
        }
        if (this.f.booleanValue()) {
            i2 = R.layout.__res_0x7f0d1e93;
        } else {
            i2 = R.layout.__res_0x7f0d1e0a;
        }
        return new C0U4E(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.b), i2, viewGroup, false), this.f);
    }

    public final void LLLLIL(int i, C0U4F c0u4f) {
        if (!this.j && HashTagCountLimitLevelExperiment.LIZJ()) {
            HashTagCountLimitLevelExperiment.LJFF(this.b, this.h, this.i);
            return;
        }
        C0U32 c0u32 = this.c;
        if (c0u32 != null) {
            c0u32.J(c0u4f.LIZ);
        }
        if (c0u4f.LIZJ != null) {
            C755570Tdg.LIZIZ(c0u4f.LIZ.getChallengeName(), c0u4f.LIZJ);
        }
        C0U4J c0u4j = c0u4f.LJI;
        if (c0u4j != null) {
            c0u4j.LIZ(i, this.b);
        }
        HashTagMobHelper hashTagMobHelper = this.d;
        if (hashTagMobHelper != null) {
            hashTagMobHelper.bl1("click_tag_button", c0u4f, Integer.valueOf(i), null, this.h, Integer.valueOf(this.e));
            if (TextUtils.equals(c0u4f.LJII, "search")) {
                this.d.jl1(c0u4f, Integer.valueOf(i));
            }
        }
    }

    public final void LLLLL(int i, RecyclerView.ViewHolder viewHolder) throws Resources.NotFoundException {
        C0U4F c0u4f;
        String strLIZ;
        int i2;
        if (i >= 0 && i < this.a.size()) {
            c0u4f = this.a.get(i);
        } else {
            c0u4f = null;
        }
        if ((viewHolder instanceof C0U4E) && c0u4f != null) {
            String challengeName = c0u4f.LIZ.getChallengeName();
            if (!challengeName.startsWith("#")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#");
                sb.append(challengeName);
                challengeName = StringBuilderCache.release(sb);
            }
            C0U4E c0u4e = (C0U4E) viewHolder;
            c0u4e.a.setText(challengeName);
            c0u4e.i.setVisibility(4);
            Iterator it = ((ArrayList) c0u4e.c).iterator();
            while (it.hasNext()) {
                ((ImageView) it.next()).setVisibility(8);
            }
            c0u4e.b.setVisibility(8);
            LinearLayout linearLayout = c0u4e.g;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            int i3 = c0u4f.LJ;
            if (i3 != 0) {
                if (i3 > 0) {
                    if (this.f.booleanValue()) {
                        if (i3 == R.drawable.__res_0x7f08334b) {
                            i3 = R.drawable.__res_0x7f08334c;
                        } else if (i3 == R.drawable.__res_0x7f08334e) {
                            i3 = R.drawable.__res_0x7f08334f;
                        }
                    }
                    c0u4e.b.setVisibility(0);
                    c0u4e.b.setImageResource(i3);
                }
            } else if (ABManager.getInstance().getIntValue(true, "enable_challenge_sug_tag", 31744, 0) == 1) {
                int i4 = c0u4f.LIZLLL;
                int i5 = 0;
                while (i4 > 0) {
                    if ((i4 & 1) == 1) {
                        ((ImageView) ((ArrayList) c0u4e.c).get(i5)).setVisibility(0);
                    }
                    i4 >>= 1;
                    i5++;
                }
            }
            HotSpotInfo hotSpotInfo = c0u4f.LIZJ;
            if (hotSpotInfo != null && !TextUtils.isEmpty(hotSpotInfo.getHeader())) {
                c0u4e.g.setVisibility(0);
                c0u4e.e.setText(c0u4f.LIZJ.getHeader());
                c0u4e.e.setTypeface(C755570Tdg.LIZLLL(this.b));
                if (!TextUtils.isEmpty(c0u4f.LIZJ.getRank())) {
                    c0u4e.f.setText(c0u4f.LIZJ.getRank());
                    c0u4e.f.setVisibility(0);
                    Typeface font = ResourcesCompat.getFont(this.b, R.font.__res_0x7f090023);
                    if (font != null) {
                        c0u4e.f.setTypeface(font);
                    }
                } else {
                    c0u4e.f.setVisibility(8);
                }
                c0u4e.b.setVisibility(8);
            } else {
                c0u4e.g.setVisibility(8);
            }
            AVChallenge aVChallenge = c0u4f.LIZ;
            String str = this.g;
            if (i == 0 && aVChallenge.isNew(str)) {
                c0u4e.d.setText(R.string.__res_0x7f117893);
                if (c0u4e.j.booleanValue()) {
                    TextView textView = c0u4e.d;
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.TextReverse2));
                } else {
                    TextView textView2 = c0u4e.d;
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getResources(), R.color.__res_0x7f0616f2));
                }
                ((ImageView) ((ArrayList) c0u4e.c).get(2)).setVisibility(8);
            } else {
                long viewCount = aVChallenge.getViewCount();
                if (viewCount < 0) {
                    strLIZ = String.valueOf(0);
                } else if (viewCount < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    strLIZ = String.valueOf(viewCount);
                } else if (viewCount < 100000000) {
                    strLIZ = C765500Tth.LIZIZ().getResources().getString(R.string.__res_0x7f113a40);
                    String strLIZ2 = C1268580j0X.LIZ(viewCount, ImSdkSlowDbOpCostLimitSettings.DEFAULT, "");
                    if (!strLIZ2.equals("10000.0")) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strLIZ2);
                        sb2.append("w");
                        strLIZ = StringBuilderCache.release(sb2);
                    }
                } else {
                    strLIZ = C1268580j0X.LIZ(viewCount, 100000000L, C765500Tth.LIZIZ().getResources().getString(R.string.__res_0x7f113a3f));
                }
                TextView textView3 = c0u4e.d;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strLIZ);
                sb3.append(C765500Tth.LIZIZ().getString(R.string.__res_0x7f1171f9));
                textView3.setText(StringBuilderCache.release(sb3));
                if (c0u4e.j.booleanValue()) {
                    TextView textView4 = c0u4e.d;
                    textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView4.getResources(), R.color.TextReverse2));
                } else {
                    TextView textView5 = c0u4e.d;
                    textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView5.getResources(), R.color.__res_0x7f0616f2));
                }
            }
            TextView textView6 = c0u4e.d;
            if (!c0u4f.LJFF) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView6.setVisibility(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.itemView, new ACListenerS10S0201000_18(this, c0u4f, i, 1));
            C0U4J c0u4j = c0u4f.LJI;
            if (c0u4j != null) {
                c0u4j.LIZIZ(i, this.b);
            }
            if (c0u4f.LIZIZ == 2) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c0u4e.h, new ATListenerS624S0100000_18(c0u4e, 5));
            }
            LLLLJI(i, c0u4f);
            return;
        }
        if ((viewHolder instanceof C0U4I) && c0u4f != null) {
            String challengeName2 = c0u4f.LIZ.getChallengeName();
            if (!challengeName2.startsWith("#")) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("#");
                sb4.append(challengeName2);
                challengeName2 = StringBuilderCache.release(sb4);
            }
            C0U4H c0u4h = (C0U4H) viewHolder;
            ((C1045303w8) c0u4h.a).setTagName(challengeName2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0u4h.a, new ACListenerS10S0201000_18(this, c0u4f, i, 2));
            LLLLJI(i, c0u4f);
        }
    }

    public C0U4D(Context context, AbstractC2274651Dts abstractC2274651Dts, Fragment fragment, List list, C0U32 c0u32, EditReportModel editReportModel, String str) {
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (abstractC2274651Dts != null) {
                this.d = (HashTagMobHelper) C0R63.LIZLLL(abstractC2274651Dts, fragmentActivity, null).get(HashTagMobHelper.class);
            } else {
                this.d = (HashTagMobHelper) C0R63.LIZIZ(fragment, fragmentActivity, null).get(HashTagMobHelper.class);
            }
        }
        this.a = list;
        this.b = context;
        this.c = c0u32;
        this.e = 1;
        this.f = false;
        this.h = editReportModel;
        this.i = str;
        this.j = true;
    }
}
