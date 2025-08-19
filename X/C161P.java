package X;

import Y.ACListenerS0S0210000_2;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiClassRankBannerStruct;
import com.ss.android.ugc.aweme.poi.search.location.HidePoiStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.161P, reason: invalid class name */
/* loaded from: classes38.dex */
public class C161P extends BaseAdapter<PoiStruct> implements InterfaceC1327750kXy {
    public int A;
    public String B;
    public PoiClassRankBannerStruct C;
    public List<PoiStruct> D;
    public boolean E;
    public int F;
    public final PoiStruct I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f4226J;
    public final boolean K;
    public boolean L;
    public boolean M;
    public Map<String, String> N;
    public boolean P;
    public C161Q x;
    public C08NB y;
    public String z;
    public String G = "";
    public String H = "";

    /* renamed from: O, reason: collision with root package name */
    public String f4227O = "";
    public final C161M Q = new C161M(this);

    @Override // X.InterfaceC1327750kXy
    public final void LJJJIL(List<PoiStruct> list) {
        this.D = list;
    }

    @Override // X.InterfaceC1327750kXy
    public final void setKeyword(String str) {
        this.z = str;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<PoiStruct> list) {
        if (this.f4226J) {
            super.LLLLZI(C898003Wd.LIZ(this.I, list));
        } else {
            super.LLLLZI(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        PoiStruct poiStruct;
        if (this.mItems.get(i) instanceof HidePoiStruct) {
            return 2;
        }
        if (!this.f4226J || (poiStruct = this.I) == null || this.E) {
            return 0;
        }
        int i2 = !C898003Wd.LIZIZ(poiStruct, this.D) ? 1 : 0;
        if (!CollectionUtils.isEmpty(this.D) && i < this.D.size() + i2) {
            if (C898003Wd.LIZIZ((PoiStruct) this.mItems.get(i), this.D)) {
                return 1;
            }
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<PoiStruct> list) {
        if (!CollectionUtils.isEmpty(this.D)) {
            list.addAll(0, this.D);
        }
        if (this.f4226J) {
            List listLIZ = C898003Wd.LIZ(this.I, list);
            if ((this.L || this.P) && TextUtils.isEmpty(this.z)) {
                listLIZ.add(0, new HidePoiStruct());
            }
            super.setData(listLIZ);
            return;
        }
        if ((this.L || this.P) && TextUtils.isEmpty(this.z)) {
            list.add(0, new HidePoiStruct());
        }
        super.setData(list);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        if (viewHolder instanceof C1419705aK) {
            C1419705aK c1419705aK = (C1419705aK) viewHolder;
            boolean z = this.M;
            String lastSelectPoiId = this.f4227O;
            Map<String, String> liveMobMap = this.N;
            c1419705aK.getClass();
            Intrinsics.checkNotNullParameter(lastSelectPoiId, "lastSelectPoiId");
            Intrinsics.checkNotNullParameter(liveMobMap, "liveMobMap");
            c1419705aK.a = liveMobMap;
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1419705aK.itemView, R.id.mbg);
            if (TextUtils.isEmpty(lastSelectPoiId)) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1419705aK.itemView, new ACListenerS0S0210000_2(c1419705aK, z, liveMobMap, 26));
            return;
        }
        int basicItemViewType = getBasicItemViewType(i);
        PoiStruct poiStruct = (PoiStruct) this.mItems.get(i);
        C161Q c161q = this.x;
        if (c161q != null) {
            c161q.LIZ(poiStruct, viewHolder.itemView, this.z, this.G, this.H);
        }
        if (basicItemViewType == 0) {
            if (this.L) {
                C290540BKf c290540BKf = (C290540BKf) viewHolder;
                c290540BKf.k2(poiStruct, i, this.z, this.B, this.C, this.f4227O, this.N);
                c290540BKf.s = this.Q;
                return;
            } else if (this.P) {
                C290540BKf c290540BKf2 = (C290540BKf) viewHolder;
                c290540BKf2.k2(poiStruct, i, this.z, this.B, this.C, this.f4227O, new LinkedHashMap());
                c290540BKf2.s = this.Q;
                return;
            } else {
                C161L c161l = (C161L) viewHolder;
                c161l.h2(poiStruct, i, this.z, this.B, this.C);
                c161l.s = this.Q;
                c161l.f4224t = this.A;
                return;
            }
        }
        C161N c161n = (C161N) viewHolder;
        c161n.h2(poiStruct, i, this.z, this.B);
        c161n.f4225m = this.Q;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        int i2;
        if (i == 2) {
            return new C1419705aK(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d293b, viewGroup, false));
        }
        if (i == 0) {
            if (this.f4226J) {
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d293f, viewGroup, false);
                final int i3 = this.F;
                return new C161L(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i3) { // from class: X.0BKj
                    public final ImageView u;

                    @Override // X.C161L, android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            k2(this, view);
                        } else {
                            OperateMonitor.onClick(view, C290580BKj.class.getName());
                            k2(this, view);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(i3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        this.u = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mbi);
                        this.p = true;
                    }

                    public static void k2(C290580BKj c290580BKj, View v) {
                        c290580BKj.getClass();
                        Intrinsics.checkNotNullParameter(v, "v");
                        if (v.getId() == R.id.r_h_res_0x7f0a78b3) {
                            EventBusWrapper.post(new C16JU(1));
                        } else {
                            super.onClick(v);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c290580BKj.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.loc2.PoiSearchSimpleStepsViewHolderSuper", "com_ss_android_ugc_aweme_poi_search_location_PoiSearchSimpleStepsViewHolderSuper_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }

                    @Override // X.C161L
                    public final void h2(PoiStruct poiStruct, int i4, String keyWord, String str, PoiClassRankBannerStruct poiClassRankBannerStruct) {
                        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
                        super.h2(poiStruct, i4, keyWord, str, poiClassRankBannerStruct);
                        if (poiStruct == null) {
                            return;
                        }
                        if (i4 == 0) {
                            this.j.setVisibility(0);
                        }
                        if (poiStruct.isSelect()) {
                            ImageView imageView = this.u;
                            Intrinsics.checkNotNull(imageView);
                            imageView.setVisibility(0);
                            this.d.setVisibility(8);
                            TextView textView = this.e;
                            if (textView != null) {
                                textView.setVisibility(8);
                            }
                        } else {
                            if (TextUtils.isEmpty(this.f4223m.distance)) {
                                this.d.setVisibility(8);
                            } else {
                                this.d.setVisibility(0);
                                this.d.setText(this.f4223m.distance);
                            }
                            ImageView imageView2 = this.u;
                            Intrinsics.checkNotNull(imageView2);
                            imageView2.setVisibility(8);
                        }
                        this.j.setText(this.a.getResources().getString(R.string.__res_0x7f11633b));
                    }
                };
            }
            if (!this.L && !this.P) {
                if (this.K) {
                    i2 = R.layout.__res_0x7f0d2940;
                } else {
                    i2 = R.layout.__res_0x7f0d2939;
                }
                return new C161L(this.F, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), i2, viewGroup, false), this.K);
            }
            return new C290540BKf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d293c, viewGroup, false), this.F);
        }
        if (this.f4226J) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d293e, viewGroup, false);
            return new C161N(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.161O
                public final ImageView n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.mbi);
                    this.l = true;
                }

                @Override // X.C161N
                public final void h2(PoiStruct poiStruct, int i4, String keyWord, String str) {
                    int i5;
                    TextView textView;
                    Intrinsics.checkNotNullParameter(keyWord, "keyWord");
                    super.h2(poiStruct, i4, keyWord, str);
                    if (poiStruct == null) {
                        return;
                    }
                    ImageView imageView = this.n;
                    Intrinsics.checkNotNull(imageView);
                    if (this.i.isSelect()) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    imageView.setVisibility(i5);
                    if (this.i.isSelect() && (textView = this.c) != null) {
                        textView.setVisibility(8);
                    }
                }
            };
        }
        return new C161N(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d293d, viewGroup, false));
    }

    public C161P(PoiStruct poiStruct, boolean z, boolean z2) {
        this.I = poiStruct;
        this.f4226J = z;
        this.K = z2;
    }
}
