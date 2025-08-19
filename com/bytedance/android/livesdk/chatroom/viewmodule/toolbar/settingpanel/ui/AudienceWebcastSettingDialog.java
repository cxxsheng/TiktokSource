package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui;

import X.C1416405Zn;
import X.C1621360sBX;
import X.C1621460sBh;
import X.C1793206tT;
import X.C183P;
import X.InterfaceC1621200sBH;
import X.InterfaceC1621410sBc;
import Y.AActionS570S0100000_2;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.profile.repository.UserSettingRepo;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item.DiggItem;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item.IndependentTaskItem;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item.PermissionGrantedItem;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item.PublicScreenConfigItem;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item.SmallWindowItem;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.model.SettingNormalModel;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AudienceWebcastSettingDialog extends CommonStandardBottomDialog {
    public C1621460sBh<? extends InterfaceC1621410sBc> adapter;
    public DataCenter dataCenter;
    public List<InterfaceC1621410sBc> models;
    public InterfaceC1621200sBH panelContext;
    public Pair<? extends InterfaceC1621200sBH, ? extends Disposable> panelContextPair;
    public RecyclerView recyclerView;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3ad0;
    }

    private final void initDialogUI() {
        DialogUIHelper dialogUIHelper = DialogUIHelper.INSTANCE;
        dialogUIHelper.updateContentBackground(true, this, new ALambdaS863S0100000_32(this, BuildConfig.VERSION_CODE));
        dialogUIHelper.updateUI(true, new ALambdaS863S0100000_32(this, 122));
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Disposable second;
        super.dismiss();
        Pair<? extends InterfaceC1621200sBH, ? extends Disposable> pair = this.panelContextPair;
        if (pair != null && (second = pair.getSecond()) != null) {
            second.dispose();
        }
    }

    private final void initRv() {
        this.recyclerView = (RecyclerView) findViewById(R.id.rou);
        C1621460sBh<? extends InterfaceC1621410sBc> c1621460sBh = new C1621460sBh<>(this.models, false);
        this.adapter = c1621460sBh;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(c1621460sBh);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.07Fv
                public final Paint a;
                public final float b;
                public final float c;

                {
                    int i;
                    Paint paint = new Paint(5);
                    if (C18561078q.LIZIZ()) {
                        i = 336992291;
                    } else {
                        i = 352321535;
                    }
                    paint.setColor(i);
                    paint.setStyle(Paint.Style.FILL);
                    this.a = paint;
                    this.b = UtilityKotlinExtentionsKt.LJIIIZ(16);
                    this.c = UtilityKotlinExtentionsKt.LJIIIZ(0.5f);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.onDraw(c, parent, state);
                    int childCount = parent.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = parent.getChildAt(i);
                        if (parent.getChildAdapterPosition(childAt) != 0) {
                            float top = childAt.getTop();
                            c.drawLine(this.b, top, parent.getMeasuredWidth() - this.b, top + this.c, this.a);
                        }
                    }
                }
            });
        }
    }

    private final void initData() {
        InterfaceC1621200sBH first;
        Pair<? extends InterfaceC1621200sBH, ? extends Disposable> pairLIZ = C183P.LIZ(new ALambdaS863S0100000_32(this, 120));
        this.panelContextPair = pairLIZ;
        if (pairLIZ != null && (first = pairLIZ.getFirst()) != null) {
            this.panelContext = first;
            addIfNotNull(this.models, SmallWindowItem.LIZIZ(first));
            List<InterfaceC1621410sBc> list = this.models;
            InterfaceC1621200sBH interfaceC1621200sBH = this.panelContext;
            InterfaceC1621200sBH interfaceC1621200sBH2 = null;
            if (interfaceC1621200sBH == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContext");
                interfaceC1621200sBH = null;
            }
            addIfNotNull(list, IndependentTaskItem.LIZ(interfaceC1621200sBH));
            List<InterfaceC1621410sBc> list2 = this.models;
            InterfaceC1621200sBH interfaceC1621200sBH3 = this.panelContext;
            if (interfaceC1621200sBH3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContext");
                interfaceC1621200sBH3 = null;
            }
            addIfNotNull(list2, DiggItem.LIZ(interfaceC1621200sBH3));
            List<InterfaceC1621410sBc> list3 = this.models;
            InterfaceC1621200sBH interfaceC1621200sBH4 = this.panelContext;
            if (interfaceC1621200sBH4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContext");
                interfaceC1621200sBH4 = null;
            }
            PermissionGrantedItem permissionGrantedItem = new PermissionGrantedItem(interfaceC1621200sBH4);
            Boolean value = C1416405Zn.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            boolean zBooleanValue = value.booleanValue();
            permissionGrantedItem.LIZIZ = zBooleanValue;
            if (zBooleanValue) {
                permissionGrantedItem.LIZJ = new UserSettingRepo();
            }
            permissionGrantedItem.LIZ.Tg().add(Disposables.LIZ(new AActionS570S0100000_2(permissionGrantedItem, 1)));
            InterfaceC1621200sBH interfaceC1621200sBH5 = this.panelContext;
            if (interfaceC1621200sBH5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContext");
                interfaceC1621200sBH5 = null;
            }
            addIfNotNull(list3, permissionGrantedItem.LIZ(interfaceC1621200sBH5));
            List<InterfaceC1621410sBc> list4 = this.models;
            C1793206tT c1793206tT = PublicScreenConfigItem.LIZ;
            InterfaceC1621200sBH interfaceC1621200sBH6 = this.panelContext;
            if (interfaceC1621200sBH6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            } else {
                interfaceC1621200sBH2 = interfaceC1621200sBH6;
            }
            addIfNotNull(list4, PublicScreenConfigItem.LIZ(interfaceC1621200sBH2));
            List<InterfaceC1621410sBc> list5 = this.models;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list5) {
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

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initDialogUI();
        initData();
        initRv();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceWebcastSettingDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.models = new ArrayList();
    }

    public final void initVm(C1621360sBX c1621360sBX) {
        RxUtilKt.LIZIZ(c1621360sBX.f.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 239), 152)), c1621360sBX.d);
    }

    private final <T> void addIfNotNull(List<T> list, T t2) {
        if (t2 != null) {
            list.add(t2);
        }
    }
}
