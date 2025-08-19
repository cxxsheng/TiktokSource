package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSwitchPanelScene$getMultiPortraitSwitchPanelAdapter$1;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraPortraitCellEnum;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GSJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GSJ extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final boolean b;
    public final InterfaceC1365705Ga c;
    public int d;
    public final List<C0GSN> e;
    public String f;
    public int g;
    public String h;
    public RecyclerView i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.e).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C0GSN c0gsn = (C0GSN) ((ArrayList) this.e).get(i);
        if (c0gsn.LIZ.getModeIdImpl() == null) {
            return LoraPortraitCellEnum.TYPE_PORTRAIT_ADD.getValue();
        }
        int taskStatusImpl = c0gsn.LIZ.getTaskStatusImpl();
        if (taskStatusImpl == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
            return LoraPortraitCellEnum.TYPE_PORTRAIT_FINISHED.getValue();
        }
        if (taskStatusImpl == AiPortraitTaskStatusEnum.AiPortraitRunning.getValue()) {
            return LoraPortraitCellEnum.TYPE_PORTRAIT_LOADING.getValue();
        }
        return LoraPortraitCellEnum.TYPE_PORTRAIT_FINISHED.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == LoraPortraitCellEnum.TYPE_PORTRAIT_FINISHED.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e39, parent, false);
            if (this.d != 1) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                LLLLJI(this.a, C427150GiE.LIZ(90.0d), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            } else {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                LLLLIL(this.a, C427150GiE.LIZ(90.0d), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            return new C0GSL(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c);
        }
        if (i == LoraPortraitCellEnum.TYPE_PORTRAIT_LOADING.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e3a, parent, false);
            if (this.d != 1) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                LLLLJI(this.a, C427150GiE.LIZ(90.0d), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            } else {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                LLLLIL(this.a, C427150GiE.LIZ(90.0d), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }
            return new C0GSK(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.c);
        }
        if (i == LoraPortraitCellEnum.TYPE_PORTRAIT_ADD.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e38, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            LLLLJI(this.a, C427150GiE.LIZ(90.0d), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new C1431305cC(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.c);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e39, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        LLLLJI(this.a, C427150GiE.LIZ(90.0d), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        return new C0GSL(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        String string;
        int i2;
        List<String> urlListImpl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0GSN currentItem = (C0GSN) ((ArrayList) this.e).get(i);
        if (holder instanceof C0GSL) {
            C0GSL c0gsl = (C0GSL) holder;
            c0gsl.getClass();
            Intrinsics.checkNotNullParameter(currentItem, "currentItem");
            C1473905j4.LIZIZ(c0gsl.c);
            C0GSJ c0gsj = c0gsl.e;
            c0gsj.LLLLJI(c0gsj.a, C427150GiE.LIZ(90.0d), c0gsl.b);
            C0GSJ c0gsj2 = c0gsl.e;
            c0gsj2.LLLLJI(c0gsj2.a, C427150GiE.LIZ(102.0d), c0gsl.c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0gsl.b, new ACListenerS7S0101000_2(i, c0gsl.e, 45));
            AiPortraitModelStruct aiPortraitModelStruct = currentItem.LIZ;
            if (!c0gsl.e.b && Intrinsics.areEqual(aiPortraitModelStruct.getModeIdImpl(), c0gsl.e.f)) {
                c0gsl.d.setVisibility(0);
                c0gsl.d.setText("默认形象");
            } else {
                c0gsl.d.setVisibility(8);
            }
            if ((c0gsl.e.g == -1 && Intrinsics.areEqual(aiPortraitModelStruct.getModeIdImpl(), c0gsl.e.h)) || i == c0gsl.e.g) {
                c0gsl.a.LIZ(aiPortraitModelStruct.getModeIdImpl());
                c0gsl.b.setBackgroundResource(R.drawable.__res_0x7f084930);
            } else {
                c0gsl.b.setBackgroundResource(R.drawable.__res_0x7f084931);
            }
            UrlStruct coverImpl = aiPortraitModelStruct.getCoverImpl();
            if (coverImpl != null && (urlListImpl = coverImpl.getUrlListImpl()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlListImpl));
                lightenImageRequestBuilderLoad.callerId("AICreationLoraPortraitSwitchAdapter");
                lightenImageRequestBuilderLoad.into(c0gsl.c);
                lightenImageRequestBuilderLoad.display();
                return;
            }
            ToolsLogUtil.e(C0GIK.LIZIZ, "CommonPortraitViewHolder", "model cover is null");
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0804e4);
            lightenImageRequestBuilderLoad2.callerId("AICreationLoraPortraitSwitchAdapter");
            lightenImageRequestBuilderLoad2.into(c0gsl.c);
            lightenImageRequestBuilderLoad2.display();
            return;
        }
        if (holder instanceof C0GSK) {
            C0GSK c0gsk = (C0GSK) holder;
            c0gsk.getClass();
            Intrinsics.checkNotNullParameter(currentItem, "currentItem");
            C1473905j4.LIZIZ(c0gsk.c);
            C0GSJ c0gsj3 = c0gsk.f;
            c0gsj3.LLLLJI(c0gsj3.a, C427150GiE.LIZ(90.0d), c0gsk.b);
            C0GSJ c0gsj4 = c0gsk.f;
            c0gsj4.LLLLJI(c0gsj4.a, C427150GiE.LIZ(102.0d), c0gsk.c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0gsk.b, new ACListenerS7S0101000_2(i, c0gsk.f, 46));
            AiPortraitModelStruct aiPortraitModelStruct2 = currentItem.LIZ;
            int waitingMinutesImpl = aiPortraitModelStruct2.getWaitingMinutesImpl();
            c0gsk.e.setVisibility(0);
            DuxTextView duxTextView = c0gsk.e;
            Resources resources = duxTextView.getResources();
            Object[] objArr = new Object[1];
            Integer numValueOf = Integer.valueOf(waitingMinutesImpl);
            if (numValueOf == null) {
                string = "1 小时";
            } else {
                int iIntValue = numValueOf.intValue() % 60;
                int iIntValue2 = (numValueOf.intValue() / 60) % 24;
                int iIntValue3 = numValueOf.intValue() / 1440;
                StringBuilder sb = new StringBuilder();
                if (iIntValue3 > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(iIntValue3);
                    sb2.append(" 天 ");
                    sb2.append(iIntValue2);
                    sb2.append(" 小时");
                    sb.append(StringBuilderCache.release(sb2));
                } else if (iIntValue2 > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(iIntValue2);
                    sb3.append(" 小时");
                    sb.append(StringBuilderCache.release(sb3));
                } else if (iIntValue > 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(iIntValue);
                    sb4.append(" 分钟");
                    sb.append(StringBuilderCache.release(sb4));
                }
                string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            objArr[0] = string;
            duxTextView.setText(resources.getString(R.string.__res_0x7f110420, objArr));
            int modelUserTypeImpl = aiPortraitModelStruct2.getModelUserTypeImpl();
            if (modelUserTypeImpl != 0) {
                if (modelUserTypeImpl != 1) {
                    i2 = R.drawable.__res_0x7f08036c;
                } else {
                    i2 = R.drawable.__res_0x7f08036a;
                }
            } else {
                i2 = R.drawable.__res_0x7f08036b;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(i2);
            lightenImageRequestBuilderLoad3.callerId("AICreationLoraPortraitSwitchAdapter");
            lightenImageRequestBuilderLoad3.into(c0gsk.c);
            lightenImageRequestBuilderLoad3.display();
            if (!c0gsk.f.b && Intrinsics.areEqual(aiPortraitModelStruct2.getModeIdImpl(), c0gsk.f.f)) {
                c0gsk.d.setVisibility(0);
                c0gsk.d.setText("默认形象");
            } else {
                c0gsk.d.setVisibility(8);
            }
            if (c0gsk.f.g == -1 && Intrinsics.areEqual(aiPortraitModelStruct2.getModeIdImpl(), c0gsk.f.h)) {
                c0gsk.a.LIZ(aiPortraitModelStruct2.getModeIdImpl());
                c0gsk.b.setBackgroundResource(R.drawable.__res_0x7f084930);
                return;
            } else if (i == c0gsk.f.g) {
                c0gsk.a.LIZ(aiPortraitModelStruct2.getModeIdImpl());
                c0gsk.b.setBackgroundResource(R.drawable.__res_0x7f084930);
                return;
            } else {
                c0gsk.b.setBackgroundResource(R.drawable.__res_0x7f084931);
                return;
            }
        }
        if (!(holder instanceof C1431305cC)) {
            return;
        }
        C1431305cC c1431305cC = (C1431305cC) holder;
        c1431305cC.getClass();
        Intrinsics.checkNotNullParameter(currentItem, "currentItem");
        if (c1431305cC.a.LIZJ()) {
            c1431305cC.b.setAlpha(1.0f);
        } else {
            c1431305cC.b.setAlpha(0.5f);
        }
    }

    public C0GSJ(Context context, boolean z, LoraMultiPortraitSwitchPanelScene$getMultiPortraitSwitchPanelAdapter$1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = context;
        this.b = z;
        this.c = listener;
        this.d = 2;
        this.e = new ArrayList();
        this.f = C0GJP.LIZIZ();
        this.g = -1;
        this.h = C0GJP.LIZLLL();
    }

    public static void LLLLIL(Context context, int i, View view) {
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = (displayMetrics.widthPixels - i) / 2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public final void LLLLJI(Context context, int i, View view) {
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = (displayMetrics.widthPixels - i) / 2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i2;
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
