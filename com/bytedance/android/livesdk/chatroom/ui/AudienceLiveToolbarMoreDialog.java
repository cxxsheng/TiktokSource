package com.bytedance.android.livesdk.chatroom.ui;

import X.AbstractC18532077n;
import X.C078V;
import X.C07A3;
import X.C18526077h;
import X.C1863407Bl;
import X.InterfaceC18578079h;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.GridLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AudienceLiveToolbarMoreDialog extends LiveToolbarMoreDialog implements InterfaceC18578079h {
    public Stack<ExtendedToolbarButton> mNeedHideConfigList;
    public List<ExtendedToolbarButton> mTempStateAreaConfigList;
    public final PublishSubject<List<ExtendedToolbarButton>> mTempStateAreaDataSubject;
    public Disposable mTempStateAreaDisposable;
    public View mTempStateAreaDivider;
    public GridLayout mTempStateAreaGridLayout;
    public long maxCountOfTempStateArea;

    private final boolean isDialogShow() {
        return isViewValid();
    }

    @Override // X.InterfaceC18578079h
    public void onUnload() {
        Disposable disposable = this.mTempStateAreaDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC18578079h
    public void reloadTempStateArea() {
        notifyDataChange(this.mTempStateAreaConfigList);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog
    public List<ExtendedToolbarButton> mergeAllToolbarButtonForDisable() {
        List<ExtendedToolbarButton> list = this.mTempStateAreaConfigList;
        List<ExtendedToolbarButton> listMergeAllToolbarButtonForDisable = super.mergeAllToolbarButtonForDisable();
        Intrinsics.checkNotNullExpressionValue(listMergeAllToolbarButtonForDisable, "mergeAllToolbarButtonForDisable(...)");
        return CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) listMergeAllToolbarButtonForDisable);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog
    public void loadAllToolbarButton() throws Throwable {
        int itemWidth = getItemWidth();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        adaptiveToolbarsDisable(mergeAllToolbarButtonForDisable());
        loadTempAreaToolbarButton(this.mTempStateAreaConfigList, itemWidth, layoutInflaterFrom);
        loadStableAreaToolbarButton(itemWidth, layoutInflaterFrom);
    }

    @Override // X.InterfaceC18578079h
    public void setTempAreaStateMaxCount(long j) {
        this.maxCountOfTempStateArea = j;
    }

    private final void notifyDataChange(List<ExtendedToolbarButton> list) {
        this.mTempStateAreaDataSubject.onNext(list);
    }

    @Override // X.InterfaceC18578079h
    public void addTempAreaStateIcon(ExtendedToolbarButton.NetworkIcon tempAreaStateItem) {
        Intrinsics.checkNotNullParameter(tempAreaStateItem, "tempAreaStateItem");
        if (C1863407Bl.LIZLLL(this.mTempStateAreaConfigList, tempAreaStateItem)) {
            return;
        }
        List<ExtendedToolbarButton> list = this.mTempStateAreaConfigList;
        C1863407Bl.LIZIZ(list, tempAreaStateItem);
        list.add(0, tempAreaStateItem);
        notifyDataChange(this.mTempStateAreaConfigList);
    }

    @Override // X.InterfaceC18578079h
    public void refreshTempAreaState(List<? extends ExtendedToolbarButton.NetworkIcon> tempAreaStateData) {
        Intrinsics.checkNotNullParameter(tempAreaStateData, "tempAreaStateData");
        C1863407Bl.LIZ(this.mTempStateAreaConfigList);
        this.mNeedHideConfigList.clear();
        this.mTempStateAreaConfigList.addAll(tempAreaStateData);
        this.mTempStateAreaDataSubject.onNext(this.mTempStateAreaConfigList);
    }

    public final void onTempAreaDataChanged(List<ExtendedToolbarButton> list) {
        C078V mToolbarManager = this.mToolbarManager;
        Intrinsics.checkNotNullExpressionValue(mToolbarManager, "mToolbarManager");
        C1863407Bl.LIZJ(list, mToolbarManager);
        C1863407Bl.LJFF(list, this.maxCountOfTempStateArea, this.mNeedHideConfigList);
        Intrinsics.checkNotNullParameter(list, "<this>");
        Collections.sort(list, C07A3.a);
        loadTempAreaToolbarButton(list, getItemWidth(), LayoutInflater.from(getContext()));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog, com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        GridLayout gridLayout;
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.z_n);
        if (viewFindViewById instanceof GridLayout) {
            gridLayout = (GridLayout) viewFindViewById;
        } else {
            gridLayout = null;
        }
        this.mTempStateAreaGridLayout = gridLayout;
        this.mTempStateAreaDivider = findViewById(R.id.z_m);
        this.mTempStateAreaDisposable = RxUtilKt.LJ(this.mTempStateAreaDataSubject).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 444), 239), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(238), 239));
    }

    @Override // X.InterfaceC18578079h
    public void removeTempAreaStateIcon(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        for (ExtendedToolbarButton extendedToolbarButton : this.mTempStateAreaConfigList) {
            if ((extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon) && Intrinsics.areEqual(((ExtendedToolbarButton.NetworkIcon) extendedToolbarButton).l, id)) {
                this.mTempStateAreaConfigList.remove(extendedToolbarButton);
                if (!this.mNeedHideConfigList.isEmpty()) {
                    if (this.mNeedHideConfigList.contains(extendedToolbarButton)) {
                        this.mNeedHideConfigList.remove(extendedToolbarButton);
                    } else if (this.mTempStateAreaConfigList.size() <= this.maxCountOfTempStateArea) {
                        this.mNeedHideConfigList.clear();
                    } else {
                        this.mNeedHideConfigList.pop();
                    }
                }
                notifyDataChange(this.mTempStateAreaConfigList);
                return;
            }
        }
    }

    private final void loadTempAreaToolbarButton(List<ExtendedToolbarButton> list, int i, LayoutInflater layoutInflater) throws Throwable {
        GridLayout gridLayout;
        if (isDialogShow() && !list.isEmpty()) {
            C078V mToolbarManager = this.mToolbarManager;
            Intrinsics.checkNotNullExpressionValue(mToolbarManager, "mToolbarManager");
            if (C1863407Bl.LJ(list, mToolbarManager)) {
                GridLayout gridLayout2 = this.mTempStateAreaGridLayout;
                if (gridLayout2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(gridLayout2);
                }
                View view = this.mTempStateAreaDivider;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIL(view);
                }
                GridLayout gridLayout3 = this.mTempStateAreaGridLayout;
                if (gridLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(gridLayout3);
                }
                for (ExtendedToolbarButton extendedToolbarButton : list) {
                    if (!this.mNeedHideConfigList.contains(extendedToolbarButton) && (gridLayout = this.mTempStateAreaGridLayout) != null) {
                        loadToolbarButton(i, layoutInflater, extendedToolbarButton, gridLayout);
                    }
                }
                return;
            }
        }
        GridLayout gridLayout4 = this.mTempStateAreaGridLayout;
        if (gridLayout4 != null) {
            UtilityKotlinExtentionsKt.LJIJI(gridLayout4);
        }
        View view2 = this.mTempStateAreaDivider;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
    }

    @Override // X.InterfaceC18578079h
    public void updateTempAreaStateIcon(long j, String iconUrl, String iconName, String iconDescription) {
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(iconDescription, "iconDescription");
        C1863407Bl.LJI(String.valueOf(j), iconUrl, iconName, iconDescription, this.mTempStateAreaConfigList);
        notifyDataChange(this.mTempStateAreaConfigList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceLiveToolbarMoreDialog(Context context, List<ExtendedToolbarButton> mTempStateAreaConfigList, List<? extends ToolbarButton> stableAreaStateConfigList, List<? extends ToolbarButton> interactStateConfigList) {
        super(context, (List<ToolbarButton>) stableAreaStateConfigList, (List<ToolbarButton>) interactStateConfigList, (AbstractC18532077n) new C18526077h(), false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mTempStateAreaConfigList, "mTempStateAreaConfigList");
        Intrinsics.checkNotNullParameter(stableAreaStateConfigList, "stableAreaStateConfigList");
        Intrinsics.checkNotNullParameter(interactStateConfigList, "interactStateConfigList");
        this.mTempStateAreaConfigList = mTempStateAreaConfigList;
        this.maxCountOfTempStateArea = 16L;
        PublishSubject<List<ExtendedToolbarButton>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.mTempStateAreaDataSubject = publishSubjectCreate;
        this.mNeedHideConfigList = new Stack<>();
    }
}
