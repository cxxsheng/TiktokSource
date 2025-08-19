package X;

import Y.ACListenerS44S0200000_32;
import Y.ACListenerS69S0100000_32;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.activityemoji.ActivityEmojiGroup;
import com.bytedance.android.live.base.model.data.activityemoji.EffectiveActivityEmojiGroup;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.interactivity.service.emoji.recent.EmojiLocalRecentManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0rCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583640rCh extends ConstraintLayout implements InterfaceC1583770rCu {
    public C849740XEz a;
    public InterfaceC1581650r9U b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public EmojiLocalRecentManager k;
    public final C1583960rDD l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f3459m;
    public final AnimatorSet n;
    public final RunnableC1356680lId o;
    public int p;
    public int q;

    private int getLayoutResource() {
        return R.layout.__res_0x7f0d42ab;
    }

    private RecyclerView.ItemDecoration getItemDecoration() {
        return new RecyclerView.ItemDecoration() { // from class: X.0rCm
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                C1583640rCh c1583640rCh = this.a;
                int i = c1583640rCh.g;
                if (i != -1 || c1583640rCh.h != -1 || c1583640rCh.i != -1 || c1583640rCh.j != -1) {
                    if (childAdapterPosition == i) {
                        rect.top = C1621630sBy.LIZJ(12.0f);
                        return;
                    }
                    int i2 = c1583640rCh.i;
                    if (childAdapterPosition == i2) {
                        rect.top = C1621630sBy.LIZJ(8.0f);
                        return;
                    }
                    int i3 = c1583640rCh.j;
                    if (childAdapterPosition == i3) {
                        rect.top = C1621630sBy.LIZJ(8.0f);
                        return;
                    }
                    int i4 = c1583640rCh.h;
                    if (childAdapterPosition == i4) {
                        rect.top = C1621630sBy.LIZJ(8.0f);
                        return;
                    }
                    if (childAdapterPosition > i4) {
                        if ((childAdapterPosition - i4) % c1583640rCh.d != 0) {
                            rect.right = c1583640rCh.D1(true);
                        }
                    } else if (childAdapterPosition > i3) {
                        if ((childAdapterPosition - i3) % c1583640rCh.d != 0) {
                            rect.right = c1583640rCh.D1(true);
                        }
                    } else if (childAdapterPosition > i2) {
                        if ((childAdapterPosition - i2) % c1583640rCh.f != 0) {
                            rect.right = c1583640rCh.D1(false);
                        }
                    } else if (childAdapterPosition > i && (childAdapterPosition - i) % c1583640rCh.d != 0) {
                        rect.right = c1583640rCh.D1(true);
                    }
                }
                rect.left = 0;
                rect.top = C1621630sBy.LIZJ(12.0f);
                rect.bottom = C1621630sBy.LIZJ(12.0f);
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.k != null) {
            ArrayList arrayList = new ArrayList();
            LinkedHashMap<String, C791050Uto> linkedHashMap = EmojiLocalRecentManager.LJFF;
            if (linkedHashMap != null) {
                Iterator<Map.Entry<String, C791050Uto>> it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getValue());
                }
            }
            if (!arrayList.isEmpty()) {
                PluginProperty<C2024107pc> pluginProperty = EmojiLocalRecentManager.LIZIZ;
                C2024107pc c2024107pc = new C2024107pc(arrayList);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, c2024107pc);
            }
        }
        MainThreadPostUtils.LIZLLL(this.o);
        this.n.cancel();
        this.n.removeAllListeners();
    }

    public void setOnEmojiSelectListener(InterfaceC1581650r9U interfaceC1581650r9U) {
        this.b = interfaceC1581650r9U;
    }

    @Override // X.InterfaceC1583770rCu
    public final void LLIZLLLIL(IActivityEmoji iActivityEmoji) {
        InterfaceC1581650r9U interfaceC1581650r9U;
        if (iActivityEmoji != null && (interfaceC1581650r9U = this.b) != null) {
            interfaceC1581650r9U.LIZLLL(iActivityEmoji);
        }
    }

    @Override // X.InterfaceC1583770rCu
    public final void LLJLILLLLZIIL(FusionEmoji fusionEmoji) {
        InterfaceC1581650r9U interfaceC1581650r9U;
        if (fusionEmoji != null && (interfaceC1581650r9U = this.b) != null) {
            interfaceC1581650r9U.LJFF(fusionEmoji);
        }
    }

    @Override // X.InterfaceC1583770rCu
    public final void H0(BaseEmoji baseEmoji) {
        String str;
        if (baseEmoji != null && this.b != null) {
            if (this.k != null) {
                EmojiLocalRecentManager.LIZLLL(baseEmoji);
            }
            InterfaceC1581650r9U interfaceC1581650r9U = this.b;
            if (baseEmoji.isLatestUseEmoji) {
                str = "frequent";
            } else {
                str = "all";
            }
            interfaceC1581650r9U.LIZIZ(baseEmoji, str);
        }
    }

    public final int D1(boolean z) {
        int i;
        int iLJJI;
        int i2;
        if (z) {
            i = this.d;
            iLJJI = this.p;
            i2 = 32;
        } else {
            i = this.f;
            iLJJI = this.q;
            i2 = 81;
        }
        if (iLJJI == -1) {
            iLJJI = ((C1621630sBy.LJJI() - C1621630sBy.LIZJ(32.0f)) - (C1621630sBy.LIZJ(i2) * i)) / (i - 1);
            if (z) {
                this.p = iLJJI;
            } else {
                int iMax = Math.max(iLJJI, C1621630sBy.LIZJ(6.0f));
                this.q = iMax;
                return iMax;
            }
        }
        return iLJJI;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.ui.NewEmojiSelectPanelV3", "com_bytedance_android_livesdk_widget_ui_NewEmojiSelectPanelV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(boolean z) {
        int i;
        int i2;
        int i3;
        List<FusionEmoji> listLJ;
        InterfaceC1702406ep<InterfaceC1576960r1v> interfaceC1702406epLD0;
        InterfaceC1576960r1v value;
        this.c = z;
        int i4 = 12;
        if (z) {
            i = 7;
        } else {
            i = 12;
        }
        this.d = i;
        if (z) {
            i2 = 4;
        } else {
            i2 = 7;
        }
        this.f = i2;
        if (z) {
            i3 = 28;
        } else {
            i3 = 84;
        }
        this.e = i3;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.list);
        C849740XEz c849740XEz = new C849740XEz();
        this.a = c849740XEz;
        c849740XEz.LLLLJI(BaseEmoji.class, new C0XF0<BaseEmoji, C1583830rD0>(this) { // from class: X.0rD1
            public final InterfaceC1583770rCu b;

            {
                this.b = this;
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, BaseEmoji baseEmoji) {
                C1583830rD0 c1583830rD0 = (C1583830rD0) viewHolder;
                c1583830rD0.h2(baseEmoji);
                c1583830rD0.b = this.b;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                return new C1583830rD0(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3cf6, viewGroup, false));
            }
        });
        this.a.LLLLJI(IActivityEmoji.class, new C0XF0<IActivityEmoji, C1583660rCj>(this) { // from class: X.0rCi
            public final InterfaceC1583770rCu b;

            {
                this.b = this;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                return new C1583660rCj(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3cf3, viewGroup, false));
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, IActivityEmoji iActivityEmoji) {
                C1583660rCj c1583660rCj = (C1583660rCj) viewHolder;
                IActivityEmoji iActivityEmoji2 = iActivityEmoji;
                c1583660rCj.getClass();
                if (iActivityEmoji2 != null) {
                    if (iActivityEmoji2.getEmoji() != null) {
                        ImageUtil.LJ(c1583660rCj.a, iActivityEmoji2.getEmoji(), 0);
                        try {
                            c1583660rCj.h2(c1583660rCj.a, iActivityEmoji2.getEmoji());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.vie.act80", "biv", "java/lang/Exception", ProfileManager.VERSION);
                            SafetyGuard.ensureNotReachHere(e, "NewEmojiSelectPanelV3");
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1583660rCj.b, new ACListenerS44S0200000_32(c1583660rCj, iActivityEmoji2, 13));
                    LiveAccessibilityHelper.LIZ(c1583660rCj.itemView, iActivityEmoji2.getName());
                }
                c1583660rCj.c = this.b;
            }
        });
        this.a.LLLLJI(C1583780rCv.class, new C0XF0<C1583780rCv, C1583800rCx>() { // from class: X.0rCw
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                return new C1583800rCx(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3cf8, viewGroup, false));
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1583780rCv c1583780rCv) {
                IImageModel iImageModel;
                C1583800rCx c1583800rCx = (C1583800rCx) viewHolder;
                C1583780rCv c1583780rCv2 = c1583780rCv;
                TextView textView = c1583800rCx.a;
                if (textView != null && c1583780rCv2 != null) {
                    textView.setText(c1583780rCv2.LIZ);
                }
                HSImageView hSImageView = c1583800rCx.b;
                if (hSImageView != null && c1583780rCv2 != null && (iImageModel = c1583780rCv2.LIZIZ) != null) {
                    ImageUtil.LJ(hSImageView, iImageModel, 0);
                    ViewGroup.LayoutParams layoutParams = c1583800rCx.b.getLayoutParams();
                    layoutParams.width = C1621630sBy.LIZJ(c1583780rCv2.LIZIZ.getWidth());
                    layoutParams.height = C1621630sBy.LIZJ(c1583780rCv2.LIZIZ.getHeight());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1583800rCx.b, layoutParams);
                    c1583800rCx.b.setVisibility(0);
                }
            }
        });
        this.a.LLLLJI(FusionEmoji.class, new C0XF0<FusionEmoji, C1583750rCs>(this) { // from class: X.0rCk
            public final InterfaceC1583770rCu b;

            {
                this.b = this;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                return new C1583750rCs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3cf5, viewGroup, false));
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, FusionEmoji fusionEmoji) {
                C1583750rCs c1583750rCs = (C1583750rCs) viewHolder;
                FusionEmoji fusionEmoji2 = fusionEmoji;
                if (fusionEmoji2 == null) {
                    c1583750rCs.getClass();
                } else {
                    ImageUtil.LJ(c1583750rCs.a, fusionEmoji2.f, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1583750rCs.a, new ACListenerS44S0200000_32(c1583750rCs, fusionEmoji2, 15));
                    LiveAccessibilityHelper.LIZ(c1583750rCs.itemView, fusionEmoji2.e);
                }
                c1583750rCs.b = this.b;
            }
        });
        recyclerView.setAdapter(this.a);
        SSGridLayoutManager sSGridLayoutManager = new SSGridLayoutManager(getContext(), this.e, 1);
        sSGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0rCq
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i5) {
                Object obj = this.LIZ.a.a.get(i5);
                if (obj instanceof C1583780rCv) {
                    return this.LIZ.e;
                }
                if (obj instanceof IActivityEmoji) {
                    C1583640rCh c1583640rCh = this.LIZ;
                    return c1583640rCh.e / c1583640rCh.f;
                }
                C1583640rCh c1583640rCh2 = this.LIZ;
                return c1583640rCh2.e / c1583640rCh2.d;
            }
        });
        recyclerView.setLayoutManager(sSGridLayoutManager);
        recyclerView.addItemDecoration(getItemDecoration());
        recyclerView.setHasFixedSize(true);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2u0_res_0x7f0abb59);
        this.f3459m = textView;
        if (textView != null) {
            boolean z2 = this.l.LJII;
            PluginProperty<Integer> pluginProperty = InterfaceC1584170rDY.LJIILL;
            int iIntValue = pluginProperty.LIZ().intValue();
            if (z2 && iIntValue < 3 && this.c) {
                UIUtils.setViewVisibility(this.f3459m, 0);
                C289910BHu.LJ(pluginProperty, Integer.valueOf(iIntValue + 1));
                MainThreadPostUtils.LIZJ(this.o, PageSessionHandleDelay.DEFAULT);
            } else {
                UIUtils.setViewVisibility(this.f3459m, 8);
            }
        }
        C1583960rDD c1583960rDD = this.l;
        if (c1583960rDD != null && c1583960rDD.LIZLLL) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hlo).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hln).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hln), new ACListenerS69S0100000_32(this, 21));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hln).setVisibility(8);
        }
        this.k = EmojiLocalRecentManager.LIZ;
        List listLIZ = EmojiLocalRecentManager.LIZ();
        if (this.c) {
            i4 = 7;
        }
        ArrayList arrayList = new ArrayList();
        List<BaseEmoji> listLIZ2 = C1583630rCg.LIZ(i4);
        if (listLIZ2.size() >= i4) {
            this.g = 0;
            arrayList.add(0, new C1583780rCv(C1621630sBy.LJJIII(R.string.__res_0x7f11962c)));
            arrayList.addAll(listLIZ2.subList(0, i4));
        } else {
            ALogger.e("NewEmojiSelectPanelV3", "not enough data!!!");
        }
        EffectiveActivityEmojiGroup effectiveActivityEmojiGroupLIZJ = C1578090r3k.LIZJ();
        if (this.l.LJI && effectiveActivityEmojiGroupLIZJ != null) {
            ActivityEmojiGroup emojiGroup = effectiveActivityEmojiGroupLIZJ.getEmojiGroup();
            this.i = arrayList.size();
            arrayList.add(this.i, new C1583780rCv(emojiGroup.getTagIcon(), emojiGroup.getName()));
            arrayList.addAll(emojiGroup.getActivityEmojiList());
        }
        InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
        if (interfaceC1583400rCJLJ != null && (interfaceC1702406epLD0 = interfaceC1583400rCJLJ.LD0()) != null && (value = interfaceC1702406epLD0.getValue()) != null) {
            listLJ = value.LJ();
        } else {
            listLJ = null;
        }
        if (this.l.LJII && listLJ != null && !listLJ.isEmpty()) {
            int size = arrayList.size();
            this.j = size;
            arrayList.add(size, new C1583780rCv(C1621630sBy.LJJIII(R.string.__res_0x7f119628)));
            arrayList.addAll(listLJ);
        }
        int size2 = arrayList.size();
        this.h = size2;
        arrayList.add(size2, new C1583780rCv(C1621630sBy.LJJIII(R.string.__res_0x7f119626)));
        arrayList.addAll(listLIZ);
        if (!Lists.isEmpty(arrayList)) {
            C849740XEz c849740XEz2 = this.a;
            c849740XEz2.a = arrayList;
            c849740XEz2.notifyDataSetChanged();
        }
    }

    public C1583640rCh(Context context, C1583960rDD c1583960rDD) {
        super(context);
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.n = new AnimatorSet();
        this.o = new RunnableC1356680lId(this);
        this.p = -1;
        this.q = -1;
        this.l = c1583960rDD;
        LayoutInflater.from(context).inflate(getLayoutResource(), this);
    }
}
