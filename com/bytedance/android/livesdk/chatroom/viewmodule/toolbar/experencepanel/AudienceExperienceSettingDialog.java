package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.experencepanel;

import X.C1367505Gs;
import X.C1408310mdu;
import X.C1620960sAt;
import X.C1621220sBJ;
import X.C1621250sBM;
import X.C1621330sBU;
import X.C1621360sBX;
import X.C1621370sBY;
import X.C1621380sBZ;
import X.C1621400sBb;
import X.C1621460sBh;
import X.C183P;
import X.C274780Aj3;
import X.InterfaceC1621200sBH;
import X.InterfaceC1621410sBc;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.live.room.api.playopt.base.LivePlayOptUtils;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.model.SettingNormalModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AudienceExperienceSettingDialog extends CommonStandardBottomDialog {
    public static final C1621370sBY Companion = new C1621370sBY();
    public C1621460sBh<? extends InterfaceC1621410sBc> adapter;
    public DataCenter dataCenter;
    public final Lazy fluencyPlayItem$delegate;
    public List<InterfaceC1621410sBc> models;
    public InterfaceC1621200sBH panelContext;
    public Pair<? extends InterfaceC1621200sBH, ? extends Disposable> panelContextPair;
    public RecyclerView recyclerView;
    public LinearLayout rootView;
    public final Lazy topSpeedModeItem$delegate;
    public TextView tvTitle;
    public View vDivider;

    @JvmStatic
    public static final void showDialog(Context context, DataCenter dataCenter) {
        Companion.getClass();
        C1621370sBY.LIZ(context, dataCenter);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3972;
    }

    private final C1620960sAt getFluencyPlayItem() {
        return (C1620960sAt) this.fluencyPlayItem$delegate.getValue();
    }

    private final C1621330sBU getTopSpeedModeItem() {
        return (C1621330sBU) this.topSpeedModeItem$delegate.getValue();
    }

    private final void initRv() {
        this.recyclerView = (RecyclerView) findViewById(R.id.rou);
        C1621460sBh<? extends InterfaceC1621410sBc> c1621460sBh = new C1621460sBh<>(this.models, TopSpeedModeUtils.LIZ());
        this.adapter = c1621460sBh;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(c1621460sBh);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            final List<InterfaceC1621410sBc> list = this.models;
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration(list) { // from class: X.0sBW
                public final List<InterfaceC1621410sBc> a;
                public final Paint b;
                public final float c;
                public final float d;

                {
                    Intrinsics.checkNotNullParameter(list, "models");
                    this.a = list;
                    Paint paint = new Paint(5);
                    paint.setColor(336992291);
                    paint.setStyle(Paint.Style.FILL);
                    this.b = paint;
                    this.c = UtilityKotlinExtentionsKt.LJIIIZ(16);
                    this.d = UtilityKotlinExtentionsKt.LJIIIZ(0.5f);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    SettingNormalModel settingNormalModel;
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.onDraw(c, parent, state);
                    Lazy lazy = LivePlayOptUtils.LIZ;
                    if (!TopSpeedModeUtils.LIZ()) {
                        int childCount = parent.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            View childAt = parent.getChildAt(i);
                            int childAdapterPosition = parent.getChildAdapterPosition(childAt);
                            if (childAdapterPosition != 0) {
                                InterfaceC1621410sBc interfaceC1621410sBc = this.a.get(childAdapterPosition);
                                if (!(interfaceC1621410sBc instanceof SettingNormalModel) || (settingNormalModel = (SettingNormalModel) interfaceC1621410sBc) == null || !settingNormalModel.LJFF) {
                                    float top = childAt.getTop();
                                    c.drawLine(this.c, top, parent.getMeasuredWidth() - this.c, top + this.d, this.b);
                                }
                            }
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    Lazy lazy = LivePlayOptUtils.LIZ;
                    if (TopSpeedModeUtils.LIZ()) {
                        outRect.bottom = UtilityKotlinExtentionsKt.LJIIJ(8);
                    }
                }
            });
        }
    }

    private final void initUI() {
        TextPaint paint;
        setApplyCommonUI(true);
        TextView textView = (TextView) findViewById(R.id._2qm_res_0x7f0abaaa);
        if (textView != null && (paint = textView.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
        this.rootView = (LinearLayout) findViewById(R.id.tix);
        this.vDivider = findViewById(R.id._34f_res_0x7f0ac328);
        this.tvTitle = (TextView) findViewById(R.id._2qm_res_0x7f0abaaa);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Disposable second;
        super.dismiss();
        C1620960sAt fluencyPlayItem = getFluencyPlayItem();
        if (fluencyPlayItem != null) {
            fluencyPlayItem.LIZ.clear();
        }
        C1621330sBU topSpeedModeItem = getTopSpeedModeItem();
        if (topSpeedModeItem != null) {
            topSpeedModeItem.LIZIZ.clear();
        }
        Pair<? extends InterfaceC1621200sBH, ? extends Disposable> pair = this.panelContextPair;
        if (pair != null && (second = pair.getSecond()) != null) {
            second.dispose();
        }
    }

    private final void initData() {
        InterfaceC1621200sBH first;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        InterfaceC1621410sBc interfaceC1621410sBcLIZ;
        InterfaceC1621410sBc interfaceC1621410sBcLIZ2;
        InterfaceC1621410sBc interfaceC1621410sBcLIZ3;
        InterfaceC1621410sBc interfaceC1621410sBcLIZ4;
        Pair<? extends InterfaceC1621200sBH, ? extends Disposable> pairLIZ = C183P.LIZ(new ALambdaS863S0100000_32(this, 97));
        this.panelContextPair = pairLIZ;
        if (pairLIZ != null && (first = pairLIZ.getFirst()) != null) {
            this.panelContext = first;
            TextView textView = this.tvTitle;
            InterfaceC1621410sBc interfaceC1621410sBcLIZ5 = null;
            if (textView != null) {
                layoutParams = textView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (TopSpeedModeUtils.LIZ()) {
                View view = this.vDivider;
                if (view != null) {
                    view.setVisibility(8);
                }
                LinearLayout linearLayout = this.rootView;
                if (linearLayout != null) {
                    linearLayout.setBackgroundResource(R.drawable.__res_0x7f08644a);
                }
                List<InterfaceC1621410sBc> list = this.models;
                C1621330sBU topSpeedModeItem = getTopSpeedModeItem();
                InterfaceC1621200sBH panelContext = this.panelContext;
                if (panelContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelContext");
                    panelContext = null;
                }
                topSpeedModeItem.getClass();
                Intrinsics.checkNotNullParameter(panelContext, "panelContext");
                DataCenter dataCenter = panelContext.getDataCenter();
                if (dataCenter != null && !DataCenterExtensionsKt.isAnchor(dataCenter, false) && DataCenterExtensionsKt.isPortrait(dataCenter, true) && TopSpeedModeUtils.LIZ()) {
                    C1621400sBb c1621400sBb = InterfaceC1621410sBc.LIZ;
                    ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(panelContext, 106);
                    ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(topSpeedModeItem, 227);
                    c1621400sBb.getClass();
                    interfaceC1621410sBcLIZ4 = C1621400sBb.LIZ(aLambdaS863S0100000_32, aLambdaS916S0100000_32);
                } else {
                    interfaceC1621410sBcLIZ4 = null;
                }
                addIfNotNull(list, interfaceC1621410sBcLIZ4);
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMargins(0, UtilityKotlinExtentionsKt.LJIIJ(12), 0, UtilityKotlinExtentionsKt.LJIIJ(22));
                }
            } else {
                View view2 = this.vDivider;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMargins(0, 12, 0, 0);
                }
                LinearLayout linearLayout2 = this.rootView;
                if (linearLayout2 != null) {
                    linearLayout2.setBackgroundColor(KtvUtilsKt.LJFF(R.color.__res_0x7f061e86));
                }
                if (PlatformExpUtils.LIZIZ()) {
                    List<InterfaceC1621410sBc> list2 = this.models;
                    C1620960sAt fluencyPlayItem = getFluencyPlayItem();
                    InterfaceC1621200sBH panelContext2 = this.panelContext;
                    if (panelContext2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelContext");
                        panelContext2 = null;
                    }
                    fluencyPlayItem.getClass();
                    Intrinsics.checkNotNullParameter(panelContext2, "panelContext");
                    DataCenter dataCenter2 = panelContext2.getDataCenter();
                    if (dataCenter2 != null && !DataCenterExtensionsKt.isAnchor(dataCenter2, false) && DataCenterExtensionsKt.isPortrait(dataCenter2, true) && PlatformExpUtils.LIZIZ()) {
                        C1621400sBb c1621400sBb2 = InterfaceC1621410sBc.LIZ;
                        ALambdaS863S0100000_32 aLambdaS863S0100000_322 = new ALambdaS863S0100000_32(panelContext2, 102);
                        ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(fluencyPlayItem, panelContext2, 79);
                        c1621400sBb2.getClass();
                        interfaceC1621410sBcLIZ2 = C1621400sBb.LIZ(aLambdaS863S0100000_322, aLambdaS505S0200000_32);
                    } else {
                        interfaceC1621410sBcLIZ2 = null;
                    }
                    addIfNotNull(list2, interfaceC1621410sBcLIZ2);
                } else {
                    List<InterfaceC1621410sBc> list3 = this.models;
                    InterfaceC1621200sBH panelContext3 = this.panelContext;
                    if (panelContext3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelContext");
                        panelContext3 = null;
                    }
                    Intrinsics.checkNotNullParameter(panelContext3, "panelContext");
                    if (!C1621220sBJ.LIZ(panelContext3)) {
                        interfaceC1621410sBcLIZ = null;
                    } else {
                        C1621400sBb c1621400sBb3 = InterfaceC1621410sBc.LIZ;
                        ALambdaS863S0100000_32 aLambdaS863S0100000_323 = new ALambdaS863S0100000_32(panelContext3, 100);
                        ALambdaS916S0100000_32 aLambdaS916S0100000_322 = new ALambdaS916S0100000_32(panelContext3, 217);
                        c1621400sBb3.getClass();
                        interfaceC1621410sBcLIZ = C1621400sBb.LIZ(aLambdaS863S0100000_323, aLambdaS916S0100000_322);
                    }
                    addIfNotNull(list3, interfaceC1621410sBcLIZ);
                }
            }
            if (C1408310mdu.LIZ.getValue().booleanValue()) {
                List<InterfaceC1621410sBc> list4 = this.models;
                InterfaceC1621200sBH panelContext4 = this.panelContext;
                if (panelContext4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelContext");
                    panelContext4 = null;
                }
                Intrinsics.checkNotNullParameter(panelContext4, "panelContext");
                if (!C1621220sBJ.LIZ(panelContext4)) {
                    interfaceC1621410sBcLIZ3 = null;
                } else {
                    C1621400sBb c1621400sBb4 = InterfaceC1621410sBc.LIZ;
                    ALambdaS863S0100000_32 aLambdaS863S0100000_324 = new ALambdaS863S0100000_32(panelContext4, 103);
                    ALambdaS916S0100000_32 aLambdaS916S0100000_323 = new ALambdaS916S0100000_32(panelContext4, 221);
                    c1621400sBb4.getClass();
                    interfaceC1621410sBcLIZ3 = C1621400sBb.LIZ(aLambdaS863S0100000_324, aLambdaS916S0100000_323);
                }
                addIfNotNull(list4, interfaceC1621410sBcLIZ3);
            }
            List<InterfaceC1621410sBc> list5 = this.models;
            C1367505Gs c1367505Gs = new C1367505Gs();
            InterfaceC1621200sBH panelContext5 = this.panelContext;
            if (panelContext5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContext");
                panelContext5 = null;
            }
            Intrinsics.checkNotNullParameter(panelContext5, "panelContext");
            if (C1621380sBZ.LIZ.getValue().getEnable()) {
                C1621400sBb c1621400sBb5 = InterfaceC1621410sBc.LIZ;
                ALambdaS863S0100000_32 aLambdaS863S0100000_325 = new ALambdaS863S0100000_32(panelContext5, 99);
                ALambdaS916S0100000_32 aLambdaS916S0100000_324 = new ALambdaS916S0100000_32(c1367505Gs, 213);
                c1621400sBb5.getClass();
                interfaceC1621410sBcLIZ5 = C1621400sBb.LIZ(aLambdaS863S0100000_325, aLambdaS916S0100000_324);
            }
            addIfNotNull(list5, interfaceC1621410sBcLIZ5);
            List<InterfaceC1621410sBc> list6 = this.models;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list6) {
                InterfaceC1621410sBc interfaceC1621410sBc = (InterfaceC1621410sBc) obj;
                if (!(interfaceC1621410sBc instanceof SettingNormalModel) || !((ArrayList) ((SettingNormalModel) interfaceC1621410sBc).LJ).isEmpty()) {
                    arrayList.add(obj);
                }
            }
            this.models = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
    }

    public final void initData(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceExperienceSettingDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.models = new ArrayList();
        this.fluencyPlayItem$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(75));
        this.topSpeedModeItem$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(76));
    }

    public final void initVm(C1621360sBX c1621360sBX) {
        RxUtilKt.LIZIZ(c1621360sBX.f.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 210), 141)), c1621360sBX.d);
        RxUtilKt.LIZIZ(c1621360sBX.h.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 211), 141)), c1621360sBX.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        initUI();
        initData();
        initRv();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("capability_status", TopSpeedModeUtils.LIZJ());
        if (((Boolean) C1621250sBM.LIZJ.c).booleanValue()) {
            str = "on";
        } else {
            str = "off";
        }
        linkedHashMap.put("topspeed_mode_on_off", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_experienceopt_page_show", linkedHashMap, C274780Aj3.class, Room.class);
    }

    private final <T> void addIfNotNull(List<T> list, T t2) {
        if (t2 != null) {
            list.add(t2);
        }
    }
}
