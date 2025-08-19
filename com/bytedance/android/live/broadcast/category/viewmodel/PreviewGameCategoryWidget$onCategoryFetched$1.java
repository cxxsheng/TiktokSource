package com.bytedance.android.live.broadcast.category.viewmodel;

import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategoryDialog;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public /* synthetic */ class PreviewGameCategoryWidget$onCategoryFetched$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public PreviewGameCategoryWidget$onCategoryFetched$1(Object obj) {
        super(0, obj, PreviewGameCategoryWidget.class, "autoLaunchGameCategoryDialog", "autoLaunchGameCategoryDialog()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        NextLiveData<Integer> nextLiveDataCl1;
        NextLiveData<Integer> nextLiveDataCl12;
        NextLiveData<Integer> nextLiveDataCl13;
        PreviewCategoryWidget previewCategoryWidget = (PreviewCategoryWidget) this.receiver;
        PreviewCategoryDialog previewCategoryDialog = previewCategoryWidget.q;
        if (previewCategoryDialog != null) {
            Intrinsics.checkNotNull(previewCategoryDialog);
            if (previewCategoryDialog.isShowing()) {
                return;
            }
        }
        CategoryNode value = previewCategoryWidget.Bh().kl1().getValue();
        if (value == null) {
            StartLiveEventViewModel startLiveEventViewModelCh = previewCategoryWidget.Ch();
            if (startLiveEventViewModelCh == null || (nextLiveDataCl13 = startLiveEventViewModelCh.cl1()) == null) {
                return;
            }
            nextLiveDataCl13.postValue(1);
            return;
        }
        if (value.isRemoved) {
            StartLiveEventViewModel startLiveEventViewModelCh2 = previewCategoryWidget.Ch();
            if (startLiveEventViewModelCh2 == null || (nextLiveDataCl12 = startLiveEventViewModelCh2.cl1()) == null) {
                return;
            }
            nextLiveDataCl12.postValue(2);
            return;
        }
        StartLiveEventViewModel startLiveEventViewModelCh3 = previewCategoryWidget.Ch();
        if (startLiveEventViewModelCh3 == null || (nextLiveDataCl1 = startLiveEventViewModelCh3.cl1()) == null) {
            return;
        }
        nextLiveDataCl1.postValue(1);
    }
}
