package X;

import Y.AOSubscribeS381S0200000_51;
import android.app.ProgressDialog;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ixigua.videomanage.entity.CreateVideoItem;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import org.json.JSONObject;

/* renamed from: X.1Gwe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2352811Gwe implements C0UY1 {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ CreateVideoItem LIZIZ;
    public final /* synthetic */ C2352821Gwf LIZJ;

    public final void LIZ(String str) {
        ProgressDialog progressDialog;
        C2352821Gwf c2352821Gwf = this.LIZJ;
        C2352851Gwi c2352851Gwi = c2352821Gwf.z;
        if (c2352851Gwi != null && (progressDialog = c2352851Gwi.a) != null && progressDialog.isShowing()) {
            C2352851Gwi c2352851Gwi2 = c2352821Gwf.z;
            QmiHandler.removeCallbacks2(c2352851Gwi2.d, c2352851Gwi2.e);
            ProgressDialog progressDialog2 = c2352851Gwi2.a;
            if (progressDialog2 != null) {
                progressDialog2.dismiss();
            }
            TextView textView = c2352851Gwi2.c;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        if ("action_delete".equals(this.LIZ)) {
            C2352821Gwf c2352821Gwf2 = this.LIZJ;
            CreateVideoItem createVideoItem = this.LIZIZ;
            c2352821Gwf2.getClass();
            if (StringUtils.isEmpty(str)) {
                InterfaceC838690WoS interfaceC838690WoSLIZ = C1345780l13.LIZ();
                FragmentActivity fragmentActivity = c2352821Gwf2.k;
                interfaceC838690WoSLIZ.showToast(fragmentActivity, fragmentActivity.getResources().getString(R.string.__res_0x7f11020f));
            }
            if ("success".equals(str)) {
                c2352821Gwf2.HV(createVideoItem, true);
                return;
            }
            InterfaceC838690WoS interfaceC838690WoSLIZ2 = C1345780l13.LIZ();
            FragmentActivity fragmentActivity2 = c2352821Gwf2.k;
            interfaceC838690WoSLIZ2.showToast(fragmentActivity2, fragmentActivity2.getResources().getString(R.string.__res_0x7f11020f));
            return;
        }
        String strOptString = null;
        if ("action_revoke".equals(this.LIZ)) {
            final C2352821Gwf c2352821Gwf3 = this.LIZJ;
            final CreateVideoItem createVideoItem2 = this.LIZIZ;
            c2352821Gwf3.getClass();
            if (StringUtils.isEmpty(str)) {
                InterfaceC838690WoS interfaceC838690WoSLIZ3 = C1345780l13.LIZ();
                FragmentActivity fragmentActivity3 = c2352821Gwf3.k;
                interfaceC838690WoSLIZ3.showToast(fragmentActivity3, fragmentActivity3.getResources().getString(R.string.__res_0x7f11020f));
                return;
            }
            try {
                strOptString = new JSONObject(str).optString("message");
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            if ("success".equals(strOptString)) {
                int i = c2352821Gwf3.v;
                if (i == 2) {
                    c2352821Gwf3.HV(createVideoItem2, false);
                    return;
                } else {
                    if (i != 1 || createVideoItem2 == null || !c2352821Gwf3.d) {
                        return;
                    }
                    C1345780l13.LIZIZ().LIZ();
                    Observable.create(new AOSubscribeS381S0200000_51(c2352821Gwf3, createVideoItem2, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(c2352821Gwf3.vV(Lifecycle.Event.ON_DESTROY)).subscribe(new Observer<CreateVideoItem>() { // from class: X.1Gwc
                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable disposable) {
                        }

                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                            InterfaceC838690WoS interfaceC838690WoSLIZ4 = C1345780l13.LIZ();
                            FragmentActivity fragmentActivity4 = c2352821Gwf3.k;
                            interfaceC838690WoSLIZ4.showToast(fragmentActivity4, fragmentActivity4.getResources().getString(R.string.__res_0x7f11022c));
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable th2) {
                            InterfaceC838690WoS interfaceC838690WoSLIZ4 = C1345780l13.LIZ();
                            FragmentActivity fragmentActivity4 = c2352821Gwf3.k;
                            interfaceC838690WoSLIZ4.showToast(fragmentActivity4, fragmentActivity4.getResources().getString(R.string.__res_0x7f11020f));
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(CreateVideoItem createVideoItem3) {
                            CreateVideoItem createVideoItem4 = createVideoItem3;
                            if (createVideoItem4 != null) {
                                createVideoItem2.update(createVideoItem4);
                                CreateVideoItem createVideoItem5 = createVideoItem2;
                                if (createVideoItem5.mIsStick) {
                                    C2352821Gwf c2352821Gwf4 = c2352821Gwf3;
                                    c2352821Gwf4.f4938t = true;
                                    c2352821Gwf4.L.LIZJ(createVideoItem5);
                                    c2352821Gwf3.f4938t = false;
                                    return;
                                }
                                int iWV = c2352821Gwf3.wV(createVideoItem5);
                                if (iWV < 0) {
                                    return;
                                }
                                c2352821Gwf3.n.notifyItemChanged(iWV);
                            }
                        }
                    });
                    return;
                }
            }
            InterfaceC838690WoS interfaceC838690WoSLIZ4 = C1345780l13.LIZ();
            FragmentActivity fragmentActivity4 = c2352821Gwf3.k;
            interfaceC838690WoSLIZ4.showToast(fragmentActivity4, fragmentActivity4.getResources().getString(R.string.__res_0x7f11020f));
            return;
        }
        if ("action_recover".equals(this.LIZ)) {
            final C2352821Gwf c2352821Gwf4 = this.LIZJ;
            final CreateVideoItem createVideoItem3 = this.LIZIZ;
            c2352821Gwf4.getClass();
            if (StringUtils.isEmpty(str)) {
                InterfaceC838690WoS interfaceC838690WoSLIZ5 = C1345780l13.LIZ();
                FragmentActivity fragmentActivity5 = c2352821Gwf4.k;
                interfaceC838690WoSLIZ5.showToast(fragmentActivity5, fragmentActivity5.getResources().getString(R.string.__res_0x7f11020f));
                return;
            }
            try {
                strOptString = new JSONObject(str).optString("message");
            } catch (Throwable th2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
            if ("success".equals(strOptString)) {
                int i2 = c2352821Gwf4.v;
                if (i2 == 5) {
                    c2352821Gwf4.HV(createVideoItem3, false);
                    return;
                } else {
                    if (i2 != 1 || createVideoItem3 == null || !c2352821Gwf4.d) {
                        return;
                    }
                    C1345780l13.LIZIZ().LIZ();
                    Observable.create(new AOSubscribeS381S0200000_51(c2352821Gwf4, createVideoItem3, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(c2352821Gwf4.vV(Lifecycle.Event.ON_DESTROY)).subscribe(new Observer<CreateVideoItem>() { // from class: X.1Gwh
                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable disposable) {
                        }

                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                            InterfaceC838690WoS interfaceC838690WoSLIZ6 = C1345780l13.LIZ();
                            FragmentActivity fragmentActivity6 = c2352821Gwf4.k;
                            interfaceC838690WoSLIZ6.showToast(fragmentActivity6, fragmentActivity6.getResources().getString(R.string.__res_0x7f11022c));
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable th3) {
                            InterfaceC838690WoS interfaceC838690WoSLIZ6 = C1345780l13.LIZ();
                            FragmentActivity fragmentActivity6 = c2352821Gwf4.k;
                            interfaceC838690WoSLIZ6.showToast(fragmentActivity6, fragmentActivity6.getResources().getString(R.string.__res_0x7f11020f));
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(CreateVideoItem createVideoItem4) {
                            CreateVideoItem createVideoItem5 = createVideoItem4;
                            if (createVideoItem5 != null) {
                                createVideoItem3.update(createVideoItem5);
                                int iWV = c2352821Gwf4.wV(createVideoItem3);
                                if (iWV >= 0) {
                                    c2352821Gwf4.n.notifyItemChanged(iWV);
                                }
                            }
                        }
                    });
                    return;
                }
            }
            InterfaceC838690WoS interfaceC838690WoSLIZ6 = C1345780l13.LIZ();
            FragmentActivity fragmentActivity6 = c2352821Gwf4.k;
            interfaceC838690WoSLIZ6.showToast(fragmentActivity6, fragmentActivity6.getResources().getString(R.string.__res_0x7f11020f));
            return;
        }
        if (!"action_publish".equals(this.LIZ)) {
            return;
        }
        final C2352821Gwf c2352821Gwf5 = this.LIZJ;
        final CreateVideoItem createVideoItem4 = this.LIZIZ;
        c2352821Gwf5.getClass();
        if (StringUtils.isEmpty(str)) {
            InterfaceC838690WoS interfaceC838690WoSLIZ7 = C1345780l13.LIZ();
            FragmentActivity fragmentActivity7 = c2352821Gwf5.k;
            interfaceC838690WoSLIZ7.showToast(fragmentActivity7, fragmentActivity7.getResources().getString(R.string.__res_0x7f11020f));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("code");
            String strOptString2 = jSONObject.optString("message", String.valueOf(R.string.__res_0x7f118ba0));
            if (iOptInt == 0) {
                C1345780l13.LIZIZ().LIZ();
                Observable.create(new AOSubscribeS381S0200000_51(c2352821Gwf5, createVideoItem4, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(c2352821Gwf5.vV(Lifecycle.Event.ON_DESTROY)).subscribe(new Observer<CreateVideoItem>() { // from class: X.1Gwd
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable disposable) {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable th3) {
                        InterfaceC838690WoS interfaceC838690WoSLIZ8 = C1345780l13.LIZ();
                        FragmentActivity fragmentActivity8 = c2352821Gwf5.k;
                        interfaceC838690WoSLIZ8.showToast(fragmentActivity8, fragmentActivity8.getResources().getString(R.string.__res_0x7f11020f));
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(CreateVideoItem createVideoItem5) {
                        CreateVideoItem createVideoItem6 = createVideoItem5;
                        if (createVideoItem6 != null) {
                            createVideoItem4.update(createVideoItem6);
                            int iWV = c2352821Gwf5.wV(createVideoItem4);
                            if (iWV >= 0) {
                                c2352821Gwf5.n.notifyItemChanged(iWV);
                            }
                        }
                    }
                });
            } else {
                C1345780l13.LIZ().showToast(c2352821Gwf5.k, strOptString2);
            }
        } catch (Throwable unused) {
        }
    }

    public C2352811Gwe(C2352821Gwf c2352821Gwf, String str, CreateVideoItem createVideoItem) {
        this.LIZJ = c2352821Gwf;
        this.LIZ = str;
        this.LIZIZ = createVideoItem;
    }
}
