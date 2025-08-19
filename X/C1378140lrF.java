package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lrF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378140lrF extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final C1377920lqt b;
    public EpTemplateWrapper c;
    public final ArrayList<EpTemplateWrapper> d;
    public InterfaceC1378170lrI e;
    public Function1<? super EpTemplateWrapper, Unit> f;
    public Function1<? super EpTemplateWrapper, Unit> g;
    public Function1<? super EpTemplateWrapper, Boolean> h;
    public InterfaceC1378120lrD i;
    public SmartImageView j;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    public final int LLLLIL(EpTemplateWrapper selectedTemplate) {
        Intrinsics.checkNotNullParameter(selectedTemplate, "selectedTemplate");
        Iterator<EpTemplateWrapper> it = this.d.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            EpTemplateWrapper next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            EpTemplateWrapper epTemplateWrapper = next;
            if (epTemplateWrapper.getId() == selectedTemplate.getId()) {
                epTemplateWrapper.setSelected(true);
                notifyItemChanged(i2);
                i = i2;
            } else {
                EpTemplateWrapper epTemplateWrapper2 = this.c;
                if (epTemplateWrapper2 != null && epTemplateWrapper.getId() == epTemplateWrapper2.getId()) {
                    epTemplateWrapper.setSelected(false);
                    notifyItemChanged(i2);
                } else if (epTemplateWrapper.isSelected()) {
                    epTemplateWrapper.setSelected(false);
                    notifyItemChanged(i2);
                }
            }
            i2 = i3;
        }
        this.c = selectedTemplate;
        return i;
    }

    public C1378140lrF(FragmentActivity context, C1377920lqt config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = context;
        this.b = config;
        this.d = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d0adb, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1378150lrG(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b.LJIILL);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        float f;
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        EpTemplateWrapper epTemplateWrapper = this.d.get(i);
        Intrinsics.checkNotNullExpressionValue(epTemplateWrapper, "get(...)");
        final EpTemplateWrapper item = epTemplateWrapper;
        final C1378150lrG c1378150lrG = (C1378150lrG) holder;
        if (i == 0) {
            this.j = c1378150lrG.f;
        }
        boolean z = this.b.LJI;
        c1378150lrG.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(item.getCoverUrl());
        lightenImageRequestBuilderLoad.resize(c1378150lrG.e, c1378150lrG.d);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f061bde);
        lightenImageRequestBuilderLoad.into(c1378150lrG.f);
        lightenImageRequestBuilderLoad.display();
        SmartImageView smartImageView = c1378150lrG.f;
        if (item.isSelected()) {
            f = c1378150lrG.b;
        } else {
            f = 0.0f;
        }
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(c1378150lrG.a);
        builderNewBuilder.LIZIZ = f;
        builderNewBuilder.LIZJ = c1378150lrG.c;
        CircleOptions circleOptionsBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(circleOptionsBuild, "build(...)");
        smartImageView.setCircleOptions(circleOptionsBuild);
        c1378150lrG.f.setImportantForAccessibility(2);
        int i2 = 8;
        if (item.getShowType() == 1) {
            c1378150lrG.g.setVisibility(8);
            c1378150lrG.l.setVisibility(8);
            c1378150lrG.h.setVisibility(0);
            c1378150lrG.k.setVisibility(0);
        } else {
            c1378150lrG.h.setVisibility(8);
            if (item.isSelected()) {
                if (z) {
                    c1378150lrG.g.setVisibility(0);
                }
                c1378150lrG.l.setVisibility(0);
                c1378150lrG.k.setVisibility(8);
                c1378150lrG.j.setVisibility(8);
            } else {
                c1378150lrG.g.setVisibility(8);
                c1378150lrG.l.setVisibility(8);
                c1378150lrG.k.setVisibility(0);
                c1378150lrG.j.setVisibility(0);
            }
        }
        c1378150lrG.k.setText(item.getTitle());
        c1378150lrG.l.setText(item.getTitle());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1378150lrG.f, new AbstractViewOnClickListenerC1378590lry() { // from class: X.0lrH
            @Override // X.AbstractViewOnClickListenerC1378590lry
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                c1378150lrG.f.setContentDescription(item.getTitle());
                InterfaceC1378170lrI interfaceC1378170lrI = this.e;
                if (interfaceC1378170lrI != null) {
                    interfaceC1378170lrI.Kv(item);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1378150lrG.g, new AbstractViewOnClickListenerC1378590lry() { // from class: X.0lr6
            @Override // X.AbstractViewOnClickListenerC1378590lry
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                InterfaceC1378120lrD interfaceC1378120lrD = this.f.i;
                if (interfaceC1378120lrD != null) {
                    interfaceC1378120lrD.ZS(item);
                }
            }
        });
        if (C720670S8o.LIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c1378150lrG.g, new View.OnLongClickListener() { // from class: X.05DX
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C05DX.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C05DX c05dx, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c05dx.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
                        }
                    } catch (Exception unused) {
                    }
                    Function1<? super EpTemplateWrapper, Unit> function1 = c05dx.a.f;
                    if (function1 != null) {
                        function1.invoke(item);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1378150lrG.f3288m, new ACListenerS16S0200000_2(this, item, 1220));
            TextView textView = c1378150lrG.f3288m;
            if (C720670S8o.LIZ) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            String templateVersion = item.getTemplateVersion();
            if (templateVersion.length() <= 0) {
                templateVersion = "null";
            }
            Function1<? super EpTemplateWrapper, Boolean> function1 = this.h;
            if (function1 != null) {
                if (function1.invoke(item).booleanValue()) {
                    str = "NLE";
                } else {
                    str = "Lv";
                }
            } else {
                str = "";
            }
            TextView textView2 = c1378150lrG.f3288m;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('-');
            sb.append(templateVersion);
            textView2.setText(StringBuilderCache.release(sb));
        }
    }
}
