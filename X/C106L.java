package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.106L, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C106L extends C106T<C106G, C106N> {
    public final C849740XEz d;
    public int e;

    public C106L(final C106W c106w) {
        super(c106w);
        C849740XEz c849740XEz = new C849740XEz();
        this.d = c849740XEz;
        c849740XEz.LLLLJI(AnchorCell.class, new C106T<AnchorCell, AnonymousClass1060>(c106w) { // from class: X.105z
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1db0, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new AnonymousClass1060(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
            @Override // X.C0XF0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r9, java.lang.Object r10) {
                /*
                    r8 = this;
                    X.1060 r9 = (X.AnonymousClass1060) r9
                    com.ss.android.ugc.aweme.anchor.api.model.AnchorCell r10 = (com.ss.android.ugc.aweme.anchor.api.model.AnchorCell) r10
                    java.lang.String r0 = "holder"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "cell"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    android.view.View r6 = r9.itemView
                    java.lang.String r0 = "itemView"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
                    android.content.Context r5 = r6.getContext()
                    com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView r1 = r9.a
                    com.ss.android.ugc.aweme.anchor.api.model.AnchorIcon r0 = r10.LIZ()
                    if (r0 == 0) goto L3a
                    java.lang.String r0 = r0.LIZ()
                L25:
                    com.ss.android.ugc.aweme.base.FrescoHelper.bindImage(r1, r0)
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r7 = r9.c
                    java.lang.String r3 = r10.getExtra()
                    if (r3 != 0) goto L32
                    java.lang.String r3 = ""
                L32:
                    int r0 = r3.length()
                    r2 = 0
                    if (r0 <= 0) goto L5c
                    goto L3c
                L3a:
                    r0 = 0
                    goto L25
                L3c:
                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L50
                    r1.<init>(r3)     // Catch: org.json.JSONException -> L50
                    java.lang.String r0 = "recommend_reason"
                    java.lang.String r1 = r1.optString(r0)     // Catch: org.json.JSONException -> L50
                    java.lang.String r0 = "self_bind"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: org.json.JSONException -> L50
                    if (r0 == 0) goto L5c
                    goto L5e
                L50:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.an.bin.ba.ce.rec153"
                    java.lang.String r2 = "issel2bi"
                    java.lang.String r1 = "org/json/JSONException"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                L5c:
                    r2 = 8
                L5e:
                    r7.setVisibility(r2)
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r9.b
                    java.lang.String r0 = r10.LIZJ()
                    r1.setText(r0)
                    int r2 = r9.getAdapterPosition()
                    X.0RxZ r0 = new X.0RxZ
                    r0.<init>()
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r6, r0)
                    com.ss.android.ugc.aweme.anchor.AnchorMainService r1 = com.ss.android.ugc.aweme.anchor.AnchorMainServiceImpl.LJFF()
                    X.106W r0 = r8.b
                    r1.LIZ(r10, r0, r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C192328105z.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
            }
        });
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1daf, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C106T<C106G, C106N>.a(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.106N
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vqh);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                recyclerView.setLayoutManager(new LinearLayoutManager(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 0, false));
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.106O
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, int i, RecyclerView parent2) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(parent2, "parent");
                        if (i == this.d.a.size() - 1) {
                            outRect.right = 0;
                        } else {
                            outRect.right = this.e;
                        }
                    }
                });
                recyclerView.setAdapter(this.d);
            }
        };
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder holder, Object obj) {
        int screenWidth;
        C106G module = (C106G) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(module, "module");
        C849740XEz c849740XEz = this.d;
        ArrayList<AnchorCell> arrayListLIZ = module.LIZ();
        if (arrayListLIZ != null) {
            c849740XEz.a = arrayListLIZ;
            Context context = holder.itemView.getContext();
            if (this.d.a.size() > 5) {
                screenWidth = ((UIUtils.getScreenWidth(context) - ((int) UIUtils.dip2Px(context, 16.0f))) - ((int) (((int) UIUtils.dip2Px(context, 50.0f)) * 5.5f))) / 5;
            } else {
                screenWidth = ((UIUtils.getScreenWidth(context) - (((int) UIUtils.dip2Px(context, 16.0f)) * 2)) - (((int) UIUtils.dip2Px(context, 50.0f)) * 5)) / 4;
            }
            this.e = screenWidth;
            C849740XEz c849740XEz2 = this.d;
            c849740XEz2.notifyItemRangeChanged(0, c849740XEz2.a.size());
        }
    }
}
