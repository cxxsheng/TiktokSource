package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS54S0200000_42;
import Y.ACListenerS6S3100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.bytedance.android.ui.ec.widget.checkbox.ECCheckBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15YF, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15YF extends RecyclerView.Adapter<C15Y9> {
    public final LiveFlashViewModel a;
    public final List<C20581015Yn> b;
    public final LayoutInflater c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        Iterator it = ((ArrayList) this.b).iterator();
        int i = 0;
        while (it.hasNext()) {
            C20581015Yn c20581015Yn = (C20581015Yn) it.next();
            i++;
            if ((c20581015Yn instanceof C15YT) && !((C15YT) c20581015Yn).LIZIZ) {
                break;
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object obj = ((ArrayList) this.b).get(i);
        if (obj instanceof C15YL) {
            return 4;
        }
        if (obj instanceof C15YS) {
            return 0;
        }
        if (!(obj instanceof C15YB) && !(obj instanceof C15YA)) {
            if (obj instanceof C15YT) {
                return 2;
            }
            if (obj instanceof C15YJ) {
                return 3;
            }
            if (obj instanceof C20580315Yg) {
                return 5;
            }
            if (obj instanceof C20579815Yb) {
                return 6;
            }
            if (obj instanceof C15YQ) {
                return 7;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid type ");
            sb.append(((ArrayList) this.b).get(i).getClass().getName());
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return 1;
    }

    public C15YF(Context context, LiveFlashViewModel liveFlashViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = liveFlashViewModel;
        this.b = new ArrayList();
        this.c = LayoutInflater.from(PluginResourcesKt.pluginContext(context, true));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C15Y9 viewHolder2 = (C15Y9) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        viewHolder2.h2((C20581015Yn) ((ArrayList) this.b).get(i), i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        C15Y9 c15y8;
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i) {
            case 0:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.c, R.layout.__res_0x7f0d0dbf, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflateView$default(...)");
                c15y8 = new C15Y9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.15YH
                    public final ECNetImageView c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                        this.c = (ECNetImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m2u);
                    }

                    @Override // X.C15Y9
                    public final void h2(C20581015Yn itemData, int i2) {
                        C15YS c15ys;
                        String str;
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                        if ((itemData instanceof C15YS) && (c15ys = (C15YS) itemData) != null && (str = c15ys.LIZIZ) != null) {
                            if (this.itemView.getTag() == null) {
                                ImagePipeline imagePipeline = Fresco.getImagePipeline();
                                if (imagePipeline != null) {
                                    imagePipeline.clearCaches();
                                }
                                this.itemView.setTag(str);
                            }
                            ECLiveImageUtils.loadPromotionSmallImage(this.c, str, 2);
                        }
                    }
                };
                break;
            case 1:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.c, R.layout.__res_0x7f0d0dc4, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflateView$default(...)");
                c15y8 = new C15Y8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                break;
            case 2:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.c, R.layout.__res_0x7f0d0dc0, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflateView$default(...)");
                c15y8 = new C15Y9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.08PI
                    public final View c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "view");
                        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.j4j);
                    }

                    @Override // X.C15Y9
                    public final void h2(C20581015Yn itemData, int i2) {
                        C15YT c15yt;
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                        if ((itemData instanceof C15YT) && (c15yt = (C15YT) itemData) != null) {
                            if (c15yt.LIZIZ) {
                                this.c.setRotation(180.0f);
                            } else {
                                this.c.setRotation(0.0f);
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS18S0200000_4(this, itemData, 28));
                    }
                };
                break;
            case 3:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.c, R.layout.__res_0x7f0d0dc5, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflateView$default(...)");
                c15y8 = new C15Y9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4) { // from class: X.15YG
                    public final TextView c;
                    public final TextView d;
                    public final TextView e;
                    public final boolean f;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        int i2;
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "view");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.tv_content);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.xkx);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id._3iz_res_0x7f0abfc0);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4.getContext();
                        if (context != null) {
                            i2 = context.getResources().getDisplayMetrics().widthPixels;
                        } else {
                            i2 = 0;
                        }
                        this.f = i2 < C1800306uc.LIZ(375.0f);
                    }

                    @Override // X.C15Y9
                    public final void h2(C20581015Yn itemData, int i2) {
                        C15YJ c15yj;
                        int i3;
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                        if ((itemData instanceof C15YJ) && (c15yj = (C15YJ) itemData) != null) {
                            TextView textView = this.c;
                            String str = c15yj.LIZJ;
                            if (str == null) {
                                str = "";
                            }
                            textView.setText(new StringBuilder(str));
                            this.d.setText(c15yj.LIZIZ);
                            TextView textView2 = this.e;
                            String str2 = c15yj.LIZLLL;
                            if (str2 == null) {
                                str2 = "";
                            }
                            textView2.setText(str2);
                            CharSequence text = this.e.getText();
                            if (text != null && text.length() > 0) {
                                this.e.setHint("");
                            } else {
                                TextView textView3 = this.e;
                                Context context = textView3.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                if (this.f) {
                                    i3 = R.string.__res_0x7f112831;
                                } else {
                                    i3 = R.string.__res_0x7f112830;
                                }
                                textView3.setHint(PluginResourcesKt.string(context, i3));
                            }
                            if (this.f) {
                                this.d.setMaxWidth(C1800306uc.LIZ(102.0f));
                            } else {
                                this.d.setMaxWidth(C1800306uc.LIZ(148.0f));
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, new ACListenerS18S0200000_4(this, itemData, 27));
                    }
                };
                break;
            case 4:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.c, R.layout.__res_0x7f0d0dbd, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflateView$default(...)");
                c15y8 = new C15Y8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5) { // from class: X.15Y7
                    public final TextView h;
                    public final TextView i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "view");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, R.id._2b5_res_0x7f0ab85e);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, R.id._2b4_res_0x7f0ab85d);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    }

                    @Override // X.C15Y8, X.C15Y9
                    public final void h2(C20581015Yn itemData, int i2) {
                        C15YL c15yl;
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                        super.h2(itemData, i2);
                        if ((itemData instanceof C15YL) && (c15yl = (C15YL) itemData) != null) {
                            LiveFlashViewModel liveFlashViewModel = this.a;
                            if (liveFlashViewModel != null && liveFlashViewModel.z && !liveFlashViewModel.y) {
                                liveFlashViewModel.y = true;
                                C20579615Xz c20579615Xz = liveFlashViewModel.x;
                                if (c20579615Xz != null) {
                                    c20579615Xz.LIZ(c15yl.LIZIZ, c15yl.LJIILLIIL);
                                }
                            }
                            if (((C15YL) itemData).LJIILLIIL) {
                                this.i.setText(R.string.__res_0x7f112827);
                                this.h.setText(R.string.__res_0x7f112825);
                            } else {
                                this.i.setText(R.string.__res_0x7f112824);
                                this.h.setText(R.string.__res_0x7f112828);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS54S0200000_42(this, itemData, 2));
                        }
                    }
                };
                break;
            case 5:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.c, R.layout.__res_0x7f0d0dc3, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "inflateView$default(...)");
                c15y8 = new C15Y9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6) { // from class: X.15Ya
                    public final RadioGroup c;
                    public final TextView d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "view");
                        this.c = (RadioGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, R.id.v8__res_0x7f0a915a);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, R.id.vfl);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, R.id.vfm);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, R.id.xkx);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    @Override // X.C15Y9
                    public final void h2(C20581015Yn itemData, int i2) {
                        final C20580315Yg c20580315Yg;
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                        if ((itemData instanceof C20580315Yg) && (c20580315Yg = (C20580315Yg) itemData) != null) {
                            this.d.setText(c20580315Yg.LIZIZ);
                            if (c20580315Yg.LIZJ == 1) {
                                this.c.check(R.id.vfl);
                            } else {
                                this.c.check(R.id.vfm);
                            }
                            this.c.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.15Yh
                                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                                public final void onCheckedChanged(RadioGroup radioGroup, int i3) {
                                    if (i3 == R.id.vfl) {
                                        c20580315Yg.LIZJ = 1;
                                    } else {
                                        c20580315Yg.LIZJ = 2;
                                    }
                                }
                            });
                        }
                    }
                };
                break;
            case 6:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.c, R.layout.__res_0x7f0d0dc1, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, "inflateView$default(...)");
                c15y8 = new C15Y9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7) { // from class: X.15YW
                    public final TextView c;
                    public final TextView d;
                    public final ECCheckBox e;
                    public final LinearLayout f;
                    public final TextView g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, "view");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, R.id.xkx);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, R.id.x2m);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, R.id.c9d);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.e = (ECCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, R.id.po_);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        this.f = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, R.id._20d_res_0x7f0abc34);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                    }

                    @Override // X.C15Y9
                    public final void h2(C20581015Yn itemData, int i2) {
                        final C20579815Yb c20579815Yb;
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                        if ((itemData instanceof C20579815Yb) && (c20579815Yb = (C20579815Yb) itemData) != null) {
                            this.c.setText(c20579815Yb.LIZIZ);
                            this.d.setText(c20579815Yb.LIZJ);
                            String str = c20579815Yb.LJI;
                            if (str != null && str.length() != 0) {
                                this.g.setText(c20579815Yb.LJI);
                                this.g.setVisibility(0);
                            } else {
                                this.g.setVisibility(8);
                            }
                            this.e.setChecked(c20579815Yb.LJFF);
                            if (c20579815Yb.LJ) {
                                this.e.setEnabled(true);
                                this.e.setClickable(true);
                                this.e.setOnCheckedChangeListener(new ECCheckBox.OnCheckedChangeListener() { // from class: X.15Yi
                                    @Override // com.bytedance.android.ui.ec.widget.checkbox.ECCheckBox.OnCheckedChangeListener
                                    public final void onCheckedChanged(ECCheckBox buttonView, boolean z) {
                                        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                                        c20579815Yb.LJFF = z;
                                    }
                                });
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, null);
                                return;
                            }
                            this.e.setEnabled(false);
                            this.e.setClickable(false);
                            this.e.setOnCheckedChangeListener(null);
                            if (c20579815Yb.LJFF) {
                                Context context = this.itemView.getContext();
                                String string = context.getString(R.string.__res_0x7f11280e);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String string2 = context.getString(R.string.__res_0x7f112815);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                String str2 = c20579815Yb.LJII;
                                if (str2 == null || str2.length() == 0) {
                                    return;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS6S3100000_4(this, string, str2, string2, 0));
                                return;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, null);
                        }
                    }
                };
                break;
            case 7:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.c, R.layout.__res_0x7f0d0dbe, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, "inflateView$default(...)");
                c15y8 = new C15Y9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8) { // from class: X.15YI
                    public final TextView c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, "view");
                        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, R.id.tv_hint);
                    }

                    @Override // X.C15Y9
                    public final void h2(C20581015Yn itemData, int i2) {
                        C15YQ c15yq;
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                        if ((itemData instanceof C15YQ) && (c15yq = (C15YQ) itemData) != null) {
                            this.c.setText(c15yq.LIZIZ);
                        }
                    }
                };
                break;
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid type ");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
        }
        c15y8.a = this.a;
        return c15y8;
    }
}
