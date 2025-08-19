package X;

import Y.ACListenerS11S0301000_30;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462620o3V extends AbstractC1462760o3j<C1462500o3J> {
    public final InterfaceC1462830o3q a;
    public final boolean b;
    public final LinearLayout c;
    public final TextView d;
    public final TextView e;
    public final HSImageView f;
    public final View g;
    public final View h;
    public final View i;
    public final View j;
    public final TextView k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final RecyclerView f3370m;
    public ObjectAnimator n;
    public final List<TextView> o;

    public final void i2() {
        if (!this.b) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJJ(this.k);
        UtilityKotlinExtentionsKt.LJIL(this.l);
        ObjectAnimator objectAnimator = this.n;
        if (objectAnimator != null && !objectAnimator.isRunning()) {
            try {
                ObjectAnimator objectAnimator2 = this.n;
                if (objectAnimator2 != null) {
                    objectAnimator2.start();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.vie.ope33", "sbutloa", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.k.setClickable(false);
        this.h.setClickable(false);
    }

    @Override // X.AbstractC1462760o3j
    public final void h2(C1462500o3J c1462500o3J) {
        boolean z;
        int size;
        TextView textView;
        C2477809gb c2477809gb;
        String str;
        String str2;
        InterfaceC1162704Zy<String> interfaceC1162704ZyCo1;
        C1462500o3J item = c1462500o3J;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC1462830o3q interfaceC1462830o3q = this.a;
        int adapterPosition = getAdapterPosition();
        this.d.setText(item.LJIIIIZZ(false));
        GenericDraweeHierarchy hierarchy = this.f.getHierarchy();
        this.f.setActualImageResource(item.f6380m);
        hierarchy.setPlaceholderImage(item.f6380m);
        hierarchy.setFailureImage(item.f6380m);
        this.k.setTag("button");
        this.f.setHierarchy(hierarchy);
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setText(item.f3369t);
        }
        List<C2477809gb> list = item.v;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String value = null;
        if (z) {
            UtilityKotlinExtentionsKt.LJIJI(this.f3370m);
            Iterator it = ((ArrayList) this.o).iterator();
            while (it.hasNext()) {
                UtilityKotlinExtentionsKt.LJIJI((View) it.next());
            }
        } else if (!C1424720n4N.LIZ.getValue().booleanValue()) {
            this.f3370m.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
            if (this.f3370m.getItemDecorationCount() <= 0) {
                this.f3370m.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05U8
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        outRect.left = C1621630sBy.LIZJ(4.0f);
                    }
                });
            }
            UtilityKotlinExtentionsKt.LJIL(this.f3370m);
            RecyclerView recyclerView = this.f3370m;
            final List<C2477809gb> listEmptyList = item.v;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            recyclerView.setAdapter(new RecyclerView.Adapter<C782550Ug6>(listEmptyList) { // from class: X.0Uug
                public final List<C2477809gb> a;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(listEmptyList, "dataList");
                    this.a = listEmptyList;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3fdc, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C782550Ug6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    C782550Ug6 holder = (C782550Ug6) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C2477809gb c2477809gb2 = this.a.get(i);
                    if (c2477809gb2.a.length() == 0) {
                        UtilityKotlinExtentionsKt.LJIJI(holder.a);
                    } else {
                        UtilityKotlinExtentionsKt.LJIL(holder.a);
                    }
                    holder.a.setText(c2477809gb2.a);
                }
            });
        } else {
            UtilityKotlinExtentionsKt.LJIJI(this.f3370m);
            Integer value2 = new SSettingKey<Integer>() { // from class: X.04Ul
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            int iIntValue = value2.intValue();
            List<C2477809gb> list2 = item.v;
            if (list2 != null) {
                size = list2.size();
            } else {
                size = 0;
            }
            int iMin = Math.min(iIntValue, size);
            for (int i = 0; i < iMin; i++) {
                if (((ArrayList) this.o).size() > i) {
                    textView = (TextView) ((ArrayList) this.o).get(i);
                } else {
                    textView = new TextView(this.itemView.getContext());
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(3);
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57F1F1F1");
                    textView.setPadding(iLJIIJ, 0, iLJIIJ, 0);
                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    textView.setTextSize(2, 10.0f);
                    textView.setBackgroundResource(R.drawable.__res_0x7f08626f);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(4);
                    this.c.addView(textView, layoutParams);
                    ((ArrayList) this.o).add(textView);
                }
                List<C2477809gb> list3 = item.v;
                if (list3 != null && (c2477809gb = list3.get(i)) != null && (str = c2477809gb.a) != null && str.length() > 0) {
                    UtilityKotlinExtentionsKt.LJIL(textView);
                    textView.setText(str);
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(textView);
                }
            }
            int size2 = ((ArrayList) this.o).size();
            while (iMin < size2) {
                UtilityKotlinExtentionsKt.LJIJI((View) ((ArrayList) this.o).get(iMin));
                iMin++;
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.l, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.n = objectAnimatorOfFloat;
        TextView textView3 = this.k;
        if (item.y) {
            textView3.setText("退出");
            textView3.setTextColor(-119723);
            textView3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08626d));
        } else {
            C0A2T c0a2t = item.w;
            if (c0a2t == null || (str2 = c0a2t.a) == null) {
                str2 = "打开";
            }
            textView3.setText(str2);
            textView3.setTextColor(-1);
            textView3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08626e));
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyCo1 = roomContextLIZLLL.co1()) != null) {
            value = interfaceC1162704ZyCo1.getValue();
        }
        if (Intrinsics.areEqual(value, item.l)) {
            i2();
        } else if (this.b) {
            UtilityKotlinExtentionsKt.LJIL(this.k);
            UtilityKotlinExtentionsKt.LJIJI(this.l);
            ObjectAnimator objectAnimator = this.n;
            if (objectAnimator != null && objectAnimator.isRunning()) {
                try {
                    ObjectAnimator objectAnimator2 = this.n;
                    if (objectAnimator2 != null) {
                        objectAnimator2.end();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.vie.ope33", "hibutloa", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            this.k.setClickable(true);
            this.h.setClickable(true);
        }
        if ((!item.i.isEmpty()) && item.i.get(0).length() > 0) {
            HSImageView hSImageView = this.f;
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(Uri.parse(item.i.get(0)));
            hSImageView.setController(pipelineDraweeControllerBuilder.build());
        }
        float f = 1.0f;
        if (item.LJIIIZ()) {
            this.f.setAlpha(0.64f);
            this.d.setAlpha(0.64f);
            this.g.setAlpha(0.0f);
        } else {
            this.f.setAlpha(1.0f);
            this.d.setAlpha(1.0f);
            this.g.setAlpha(1.0f);
        }
        View view = this.h;
        if (C1462720o3f.LIZ[item.b.ordinal()] == 1) {
            f = 0.5f;
        }
        view.setAlpha(f);
        if (item.y) {
            UtilityKotlinExtentionsKt.LJIJJLI(this.i, true);
            UtilityKotlinExtentionsKt.LJIJJLI(this.g, false);
            UtilityKotlinExtentionsKt.LJIJJLI(this.j, false);
        } else if (item.z) {
            UtilityKotlinExtentionsKt.LJIJJLI(this.j, true);
            UtilityKotlinExtentionsKt.LJIJJLI(this.i, false);
            UtilityKotlinExtentionsKt.LJIJJLI(this.g, false);
        } else if (item.LJIIJ()) {
            UtilityKotlinExtentionsKt.LJIJJLI(this.g, true);
            UtilityKotlinExtentionsKt.LJIJJLI(this.i, false);
            UtilityKotlinExtentionsKt.LJIJJLI(this.j, false);
            String strLJII = item.LJII();
            if (strLJII != null && strLJII.length() > 0) {
                ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getBroadcastDotManager().LJFF(strLJII);
            }
        } else {
            UtilityKotlinExtentionsKt.LJIJJLI(this.i, false);
            UtilityKotlinExtentionsKt.LJIJJLI(this.g, false);
            UtilityKotlinExtentionsKt.LJIJJLI(this.j, false);
        }
        if (interfaceC1462830o3q != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            interfaceC1462830o3q.LIZJ(itemView, item, adapterPosition);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS11S0301000_30(adapterPosition, this, item, interfaceC1462830o3q, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, new ACListenerS11S0301000_30(adapterPosition, this, item, interfaceC1462830o3q, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1462620o3V(View itemView, InterfaceC1462830o3q interfaceC1462830o3q, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC1462830o3q;
        this.b = z;
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zub);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0ku_res_0x7f0aad1a);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.txt_subtitle);
        this.f = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kz__res_0x7f0a4a8c);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.red_dot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_2_res_0x7f0a2d01);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bzz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ccz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pw5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.l = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zy__res_0x7f0aa912);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f3370m = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.o = new ArrayList();
    }
}
