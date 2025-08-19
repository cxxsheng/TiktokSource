package X;

import Y.ACListenerS40S0100000_2;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateView;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.shortvideo.model.SearchMusicMiddlePageLynxBean;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1DMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2258761DMh extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public C2258861DMr b;
    public InterfaceC2258751DMg c;
    public final /* synthetic */ SearchMusicIntermediateView e;
    public final ArrayList<Object> a = new ArrayList<>();
    public final C2258771DMi d = new InterfaceC286400B4h() { // from class: X.1DMi
        @Override // X.InterfaceC286400B4h
        public final void LIZ(MusicSearchHistory history, C288120BAx viewHolder) {
            Intrinsics.checkNotNullParameter(history, "history");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            C2258861DMr c2258861DMr = this.LIZ.b;
            if (c2258861DMr != null) {
                c2258861DMr.Dy(history, viewHolder);
            }
        }

        @Override // X.InterfaceC286400B4h
        public final void LIZIZ(MusicSearchHistory history, C288120BAx viewHolder) {
            Intrinsics.checkNotNullParameter(history, "history");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            C2258861DMr c2258861DMr = this.LIZ.b;
            if (c2258861DMr != null) {
                c2258861DMr.uv(history, viewHolder);
            }
        }

        @Override // X.InterfaceC286400B4h
        public final void LIZJ(MusicSearchHistory history, C288120BAx viewHolder) {
            Intrinsics.checkNotNullParameter(history, "history");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            C2258861DMr c2258861DMr = this.LIZ.b;
            if (c2258861DMr != null) {
                c2258861DMr.ml(history, viewHolder);
            }
        }
    };

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1DMi] */
    public C2258761DMh(SearchMusicIntermediateView searchMusicIntermediateView) {
        this.e = searchMusicIntermediateView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object obj = this.a.get(i);
        if (obj instanceof MusicSearchHistory) {
            return 1024;
        }
        if (obj instanceof C1DMQ) {
            return 1025;
        }
        if (obj instanceof C1DMS) {
            return 1026;
        }
        if (obj instanceof C962360b2d) {
            return 1041;
        }
        if (obj instanceof C1DMR) {
            return 1027;
        }
        if (obj instanceof C1DMT) {
            return 16384;
        }
        if (obj instanceof SearchMusicMiddlePageLynxBean) {
            return 20480;
        }
        return super.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C962360b2d c962360b2d;
        C1AI9 c1ai9;
        SearchMusicMiddlePageLynxBean searchMusicMiddlePageLynxBean;
        InterfaceC2258751DMg interfaceC2258751DMg;
        MusicSearchHistory musicSearchHistory;
        C288120BAx c288120BAx;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        if (itemViewType != 1041) {
            if (itemViewType != 20480) {
                switch (itemViewType) {
                    case 1024:
                        Object obj = this.a.get(i);
                        if ((obj instanceof MusicSearchHistory) && (musicSearchHistory = (MusicSearchHistory) obj) != null && (holder instanceof C288120BAx) && (c288120BAx = (C288120BAx) holder) != null) {
                            c288120BAx.c = musicSearchHistory;
                            c288120BAx.b.setText(musicSearchHistory.getKeyword());
                            InterfaceC286400B4h interfaceC286400B4h = c288120BAx.d;
                            if (interfaceC286400B4h != null) {
                                interfaceC286400B4h.LIZJ(musicSearchHistory, c288120BAx);
                                break;
                            }
                        }
                        break;
                    case 1025:
                        Object obj2 = this.a.get(i);
                        if (!(obj2 instanceof C1DMQ) || obj2 == null || (holder instanceof C1242504mq)) {
                        }
                        break;
                    case 1026:
                        Object obj3 = this.a.get(i);
                        if (!(obj3 instanceof C1DMS) || obj3 == null || (holder instanceof C1242604mr)) {
                        }
                        break;
                    case 1027:
                        Object obj4 = this.a.get(i);
                        if (!(obj4 instanceof C1DMR) || obj4 == null || (holder instanceof C2258811DMm)) {
                        }
                        break;
                }
                return;
            }
            Object obj5 = this.a.get(i);
            if (!(obj5 instanceof SearchMusicMiddlePageLynxBean) || (searchMusicMiddlePageLynxBean = (SearchMusicMiddlePageLynxBean) obj5) == null || (interfaceC2258751DMg = this.c) == null) {
                return;
            }
            interfaceC2258751DMg.LIZ(i, holder, searchMusicMiddlePageLynxBean);
            return;
        }
        Object obj6 = this.a.get(i);
        if (!(obj6 instanceof C962360b2d) || (c962360b2d = (C962360b2d) obj6) == null || !(holder instanceof C1AI9) || (c1ai9 = (C1AI9) holder) == null) {
            return;
        }
        c1ai9.a.setData(c962360b2d.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.1DMd] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        boolean darkMode = false;
        if (i != 1024) {
            if (i != 1041) {
                if (i != 16384) {
                    if (i != 20480) {
                        if (i != 1026) {
                            if (i != 1027) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e51, parent, false);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                                SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = this.e.b;
                                if (searchMusicIntermediateWrapper != null) {
                                    darkMode = searchMusicIntermediateWrapper.getDarkMode();
                                }
                                return new C1242504mq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, darkMode, new InterfaceC1235104le() { // from class: X.1DMl
                                    @Override // X.InterfaceC1235104le
                                    public final void onClick() {
                                        C2258861DMr c2258861DMr = this.LIZ.b;
                                        if (c2258861DMr != null) {
                                            c2258861DMr.DK();
                                        }
                                    }
                                });
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e52, parent, false);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                            return new C2258811DMm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e53, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper2 = this.e.b;
                        if (searchMusicIntermediateWrapper2 != null) {
                            darkMode = searchMusicIntermediateWrapper2.getDarkMode();
                        }
                        return new C1242604mr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, darkMode, new InterfaceC1235204lf() { // from class: X.1DMk
                            @Override // X.InterfaceC1235204lf
                            public final void onClick() {
                                C2258861DMr c2258861DMr = this.LIZ.b;
                                if (c2258861DMr != null) {
                                    c2258861DMr.Oc();
                                }
                            }
                        });
                    }
                    InterfaceC2258751DMg interfaceC2258751DMg = this.c;
                    Intrinsics.checkNotNull(interfaceC2258751DMg);
                    return interfaceC2258751DMg.LIZIZ(parent);
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e50, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
                SearchMusicIntermediateWrapper searchMusicIntermediateWrapper3 = this.e.b;
                if (searchMusicIntermediateWrapper3 != null) {
                    searchMusicIntermediateWrapper3.getDarkMode();
                }
                final ?? r0 = new InterfaceC1255804oz() { // from class: X.1DMd
                    @Override // X.InterfaceC1255804oz
                    public final void onClick() {
                        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper4;
                        C2258861DMr c2258861DMr = this.LIZ.b;
                        if (c2258861DMr != null && (searchMusicIntermediateWrapper4 = c2258861DMr.a.b) != null) {
                            searchMusicIntermediateWrapper4.LJFF();
                        }
                    }
                };
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, r0) { // from class: X.0570
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "itemView");
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id._2fh_res_0x7f0ab8e6)).setText(C817760Vvn.LJ().getString(R.string.__res_0x7f1160bc));
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.jg7);
                        imageView.setImageResource(R.drawable.__res_0x7f0828d6);
                        Intrinsics.checkNotNull(imageView);
                        ViewCompat.setAccessibilityDelegate(imageView, new C13488059n());
                        imageView.setContentDescription(C817760Vvn.LJ().getString(R.string.__res_0x7f1160bc));
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.kd4)).setImageResource(R.drawable.__res_0x7f082949);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, new ACListenerS40S0100000_2(r0, 3228));
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.w_d_res_0x7f0a97dd);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                        }
                    }
                };
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e56, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
            return new C1AI9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, new InterfaceC2258831DMo() { // from class: X.1DMj
                @Override // X.InterfaceC2258831DMo
                public final void LIZ(C1DMK sugWord) {
                    Intrinsics.checkNotNullParameter(sugWord, "sugWord");
                    C2258861DMr c2258861DMr = this.LIZ.b;
                    if (c2258861DMr != null) {
                        c2258861DMr.nO(sugWord);
                    }
                }

                @Override // X.InterfaceC2258831DMo
                public final void LIZIZ(C1DMK sugWord) {
                    Intrinsics.checkNotNullParameter(sugWord, "sugWord");
                    C2258861DMr c2258861DMr = this.LIZ.b;
                    if (c2258861DMr != null) {
                        c2258861DMr.aV(sugWord);
                    }
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e50, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "inflate(...)");
        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper4 = this.e.b;
        if (searchMusicIntermediateWrapper4 != null) {
            darkMode = searchMusicIntermediateWrapper4.getDarkMode();
        }
        return new C288120BAx(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, darkMode, this.d);
    }
}
