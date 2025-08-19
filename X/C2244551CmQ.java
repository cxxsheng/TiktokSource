package X;

import X.C0G80;
import X.InterfaceC2239708jI;

/* renamed from: X.1CmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2244551CmQ<T extends C0G80, K extends InterfaceC2239708jI> implements InterfaceC410620Fwf {
    public T mModel;
    public K mView;

    @Override // X.InterfaceC410620Fwf
    public void onFailed(Exception exc) {
    }

    @Override // X.InterfaceC410620Fwf
    public void onSuccess() {
    }

    public void showLoading() {
    }

    public T getModel() {
        return this.mModel;
    }

    public boolean isBindView() {
        if (this.mView != null) {
            return true;
        }
        return false;
    }

    public void unBindView() {
        this.mView = null;
        unBindModel();
    }

    public boolean isLoading() {
        T t2 = this.mModel;
        if (t2 != null && t2.isLoading()) {
            return true;
        }
        return false;
    }

    public void reBindModel() {
        T t2 = this.mModel;
        if (t2 == null) {
            return;
        }
        t2.addNotifyListener(this);
    }

    public void unBindModel() {
        T t2 = this.mModel;
        if (t2 != null) {
            t2.clearNotifyListener(this);
            this.mModel.onUnbind();
            this.mModel = null;
        }
    }

    /* renamed from: bindView, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void LJJ(K k) {
        this.mView = k;
    }

    public void bindModel(T t2) {
        this.mModel = t2;
        if (t2 != null) {
            t2.addNotifyListener(this);
        }
    }

    public boolean sendRequest(Object... objArr) {
        if (this.mModel == null || isLoading() || !this.mModel.sendRequest(objArr)) {
            return false;
        }
        showLoading();
        return true;
    }
}
