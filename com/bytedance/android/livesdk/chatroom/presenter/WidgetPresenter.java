package com.bytedance.android.livesdk.chatroom.presenter;

import X.C06GX;
import X.C1634230sWI;
import X.C1634400sWZ;
import X.C945080aal;
import X.InterfaceC1631180sRN;
import X.InterfaceC1634260sWL;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public abstract class WidgetPresenter<T extends IWidget> extends C06GX<T> {
    public C945080aal b;
    public DataCenter mDataCenter;
    public IMessageManager mMessageManager;

    public <D> InterfaceC1631180sRN<D> autoDispose() {
        return C1634230sWI.LJFF(getViewInterface());
    }

    public String getLogTag() {
        return getClass().getName();
    }

    public <D> InterfaceC1631180sRN<D> activityAutoDispose() {
        return C1634230sWI.LJFF((LifecycleOwner) getViewInterface().getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C06GX
    public void detachView() {
        IMessageManager iMessageManager;
        if ((this instanceof OnMessageListener) && (iMessageManager = this.mMessageManager) != null) {
            iMessageManager.removeMessageListener((OnMessageListener) this);
        }
        this.mDataCenter = null;
        super.detachView();
    }

    public <D> InterfaceC1631180sRN<D> activityAutoDisposeWithTransformer() {
        if (this.b == null) {
            this.b = new C945080aal();
        }
        return C1634230sWI.LIZ(C1634400sWZ.LIZJ((LifecycleOwner) getViewInterface().getContext(), Lifecycle.Event.ON_DESTROY), this.b);
    }

    public <D> InterfaceC1631180sRN<D> autoDisposeWithTransformer() {
        if (this.b == null) {
            this.b = new C945080aal();
        }
        if (getViewInterface() == null) {
            Boolean value = new SSettingKey<Boolean>() { // from class: X.0C5z
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.booleanValue()) {
                return C1634230sWI.LIZIZ(new InterfaceC1634260sWL() { // from class: X.0C60
                    @Override // X.InterfaceC1634260sWL
                    public final CompletableSource LIZ() {
                        return Completable.complete();
                    }
                });
            }
        }
        return C1634230sWI.LIZ(C1634400sWZ.LIZJ(getViewInterface(), Lifecycle.Event.ON_DESTROY), this.b);
    }

    public final void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // X.C06GX
    public void attachView(T t2) {
        super.attachView((WidgetPresenter<T>) t2);
        if (t2 != null) {
            DataCenter dataCenter = t2.getDataCenter();
            this.mDataCenter = dataCenter;
            if (dataCenter != null) {
                this.mMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
            }
        }
    }
}
