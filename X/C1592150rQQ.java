package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: X.0rQQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592150rQQ implements InterfaceC1647770ss8, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1647770ss8
    public final void excActionBySetting(final String str) throws Throwable {
        Single.create(new SingleOnSubscribe() { // from class: X.0rQP
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Object> singleEmitter) {
                ICurrentInteractionUiAction currentInteractionUiAction;
                IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(ILiveService.class);
                if (iMiddlewareLiveService != null && (currentInteractionUiAction = iMiddlewareLiveService.getCurrentInteractionUiAction()) != null) {
                    currentInteractionUiAction.excActionBySetting(str);
                }
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new LiveEmptyObserver());
    }

    @Override // X.InterfaceC1647770ss8
    public final void showInteractionAndEnterRoom(final String str) throws Throwable {
        Single.create(new SingleOnSubscribe() { // from class: X.0o06
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Object> singleEmitter) {
                ICurrentInteractionUiAction currentInteractionUiAction;
                IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(ILiveService.class);
                if (iMiddlewareLiveService != null && (currentInteractionUiAction = iMiddlewareLiveService.getCurrentInteractionUiAction()) != null) {
                    currentInteractionUiAction.showInteractionAndEnterRoom(str);
                }
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new LiveEmptyObserver());
    }

    @Override // X.InterfaceC1647770ss8
    public final void showInteractionMask(final String str) throws Throwable {
        Single.create(new SingleOnSubscribe() { // from class: X.0rQO
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Object> singleEmitter) {
                ICurrentInteractionUiAction currentInteractionUiAction;
                IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(ILiveService.class);
                if (iMiddlewareLiveService != null && (currentInteractionUiAction = iMiddlewareLiveService.getCurrentInteractionUiAction()) != null) {
                    currentInteractionUiAction.showInteractionMask(str);
                }
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new LiveEmptyObserver());
    }
}
