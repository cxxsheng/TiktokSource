package X;

import Y.AActionS591S0100000_30;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS180S0000000_15;
import android.app.Dialog;
import android.os.Message;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.broadcast.api.CoreRoomApi;
import com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog;
import com.bytedance.android.live.broadcast.model.WaitingReviewInfo;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;

/* renamed from: X.0o1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461640o1v extends AbstractC1450820nkT implements WeakHandler.IHandler {
    public static final /* synthetic */ int p = 0;
    public final String b;
    public final long c;
    public final WeakHandler d;
    public Disposable f;
    public boolean h;
    public int i;
    public int j;
    public IllegalReviewDialog k;
    public Dialog l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1447900nfl f3366m;
    public long n;
    public final String o;
    public int e = 10;
    public int g = 1;

    @Override // X.AbstractC1450820nkT
    public final void LJJJLL() {
        this.h = false;
    }

    static {
        new SpannableString("");
    }

    @Override // X.AbstractC1450820nkT
    public final void LJJJJL() {
        Disposable disposable = this.f;
        if (disposable != null && !disposable.isDisposed()) {
            this.f.dispose();
        }
    }

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        QmiHandler.removeMessages2(this.d, 1);
        QmiHandler.removeMessages2(this.d, 2);
    }

    @Override // X.AbstractC1450820nkT
    public final void LJJJLIIL() {
        if (getViewInterface() == null) {
            return;
        }
        getViewInterface().cP();
        InterfaceC940100aSj interfaceC940100aSjRoomInteractService = ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).roomInteractService();
        C940080aSh c940080aSh = (C940080aSh) interfaceC940100aSjRoomInteractService;
        c940080aSh.LIZIZ(this.c, this.d);
    }

    public final void LJJJLZIJ() {
        QmiHandler.removeMessages2(this.d, 2);
        this.g = 3;
        int i = C0AT7.LIZ;
        Observable<C12M5<WaitingReviewInfo>> reviewInfo = ((CoreRoomApi) LiveBroadcastBaseClient.LIZ(CoreRoomApi.class)).getReviewInfo(this.c);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        reviewInfo.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30(this, 105), new AConsumerS117S0100000_30(this, 106));
    }

    @Override // X.AbstractC1450820nkT
    public final void LJJJJZ() {
        QmiHandler.removeMessages2(this.d, 1);
        QmiHandler.removeMessages2(this.d, 2);
        this.g = 1;
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
            this.f = null;
        }
        if (getViewInterface() != null) {
            getViewInterface().Gn(false);
            this.h = false;
            getViewInterface().tP(null, null, false);
            getViewInterface().EG();
        }
        IllegalReviewDialog illegalReviewDialog = this.k;
        if (illegalReviewDialog != null) {
            illegalReviewDialog.dismiss();
        }
    }

    public final void LJJJZ() {
        SpannableString spannableString;
        if (getViewInterface() == null) {
            return;
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a54e);
        if (this.i <= 1) {
            spannableString = new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f11a082));
        } else {
            spannableString = new SpannableString(String.format(Locale.CHINA, C1621630sBy.LJJIII(R.string.__res_0x7f11a466), Integer.valueOf(this.j)));
            spannableString.setSpan(new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f06200e)), 4, String.valueOf(this.j).length() + 4, 18);
        }
        getViewInterface().tP(strLJJIII, spannableString, true);
    }

    @Override // X.AbstractC1450820nkT
    public final void LJJJJZI(InterfaceC1450950nkg interfaceC1450950nkg) {
        if (interfaceC1450950nkg instanceof IllegalReviewDialog) {
            this.k = (IllegalReviewDialog) interfaceC1450950nkg;
        }
    }

    @Override // X.AbstractC1450820nkT
    public final void LJJJJLL(int i) {
        int i2 = C0AT7.LIZ;
        Observable<C12M5<Unit>> observableCancelEducation = ((CoreRoomApi) LiveBroadcastBaseClient.LIZ(CoreRoomApi.class)).cancelEducation(String.valueOf(this.c), String.valueOf(this.n), i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableCancelEducation.compose(new C945080aal()).subscribe(new AConsumerS180S0000000_15(0), new AConsumerS180S0000000_15(1));
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (getViewInterface() != null && this.g != 1) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    if (i == 25 && (message.obj instanceof ApiException) && getViewInterface() != null) {
                        LJJJJZ();
                        if (getViewInterface() != null) {
                            getViewInterface().SI(3, null, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                int i2 = C0AT7.LIZ;
                Observable<C12M5<WaitingReviewInfo>> reviewInfo = ((CoreRoomApi) LiveBroadcastBaseClient.LIZ(CoreRoomApi.class)).getReviewInfo(this.c);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                reviewInfo.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30(this, 107), new AConsumerS117S0100000_30(this, 108));
                return;
            }
            getViewInterface().Pp();
            HashMap map = new HashMap();
            map.put("result", "timeup");
            C2359291HGy.LIZLLL().sendLog("livesdk_feedbakc_shield_review_result", map, new Object[0]);
        }
    }

    @Override // X.AbstractC1450820nkT
    public final void LJJJJLI(final C1481430oXq c1481430oXq) {
        if (getViewInterface() != null && c1481430oXq != null) {
            int i = c1481430oXq.b;
            if (2 == i && this.g == 1) {
                this.g = 2;
                this.e = 10;
                String string = C1596160rWt.LJII(c1481430oXq.f3393m, "", false).toString();
                getViewInterface().ds(string);
                getViewInterface().dN(C1596160rWt.LJII(c1481430oXq.n, "", false).toString());
                String str = String.format(Locale.CHINA, this.b, Integer.valueOf(this.e));
                if (c1481430oXq.k != null && !TextUtils.isEmpty(c1481430oXq.l)) {
                    getViewInterface().C6(c1481430oXq.l, C1596160rWt.LJII(c1481430oXq.k, "", false), true);
                } else {
                    getViewInterface().C6(null, null, false);
                }
                getViewInterface().bE(str, false);
                getViewInterface().Gn(true);
                getViewInterface().SI(2, C1621630sBy.LJJIIJ(R.string.__res_0x7f1197f8, string), true);
                this.d.sendEmptyMessageDelayed(1, 600000L);
                Disposable disposable = this.f;
                if (disposable == null || disposable.isDisposed()) {
                    Observable<Long> observableLJ = C1631590sS2.LJ(0L, 10L, 1000L, 1000L, TimeUnit.MILLISECONDS);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    this.f = observableLJ.compose(new C945080aal()).doOnComplete(new AActionS591S0100000_30(this, 4)).subscribe(new AConsumerS117S0100000_30(this, 109));
                }
                InterfaceC1447900nfl interfaceC1447900nfl = this.f3366m;
                if (interfaceC1447900nfl != null) {
                    interfaceC1447900nfl.LIZIZ(true);
                    return;
                }
                return;
            }
            if ((3 == i || 16 == i) && this.g != 1) {
                if (getViewInterface() != null && 3 == c1481430oXq.b) {
                    getViewInterface().fr();
                    getViewInterface().SI(3, C1621630sBy.LJJIII(R.string.__res_0x7f1197f9), true);
                }
                if (16 == c1481430oXq.b) {
                    C944660aa5 c944660aa5LIZIZ = NewBroadcastMonitor.LIZIZ(NewBroadcastMonitor.SERVICE.SERVICE_REVIEW_EDUCATION_MSG);
                    c944660aa5LIZIZ.LJIILJJIL("resume");
                    c944660aa5LIZIZ.LIZ().LIZ();
                }
                LJJJJZ();
                HashMap map = new HashMap();
                map.put("result", "success");
                C2359291HGy.LIZLLL().sendLog("livesdk_feedbakc_shield_review_result", map, new Object[0]);
                InterfaceC1447900nfl interfaceC1447900nfl2 = this.f3366m;
                if (interfaceC1447900nfl2 == null) {
                    return;
                }
                interfaceC1447900nfl2.LIZIZ(false);
                return;
            }
            if (4 == i) {
                InterfaceC1461670o1y viewInterface = getViewInterface();
                if (viewInterface == null) {
                    return;
                }
                viewInterface.f8(C1596160rWt.LJII(c1481430oXq.f3393m, "", false).toString(), C1596160rWt.LJII(c1481430oXq.n, "", false).toString());
                viewInterface.SI(4, C1596160rWt.LJII(c1481430oXq.f3393m, "", false).toString(), true);
                return;
            }
            if (15 != i) {
                return;
            }
            C944660aa5 c944660aa5LIZIZ2 = NewBroadcastMonitor.LIZIZ(NewBroadcastMonitor.SERVICE.SERVICE_REVIEW_EDUCATION_MSG);
            c944660aa5LIZIZ2.LJIILJJIL("block");
            c944660aa5LIZIZ2.LJIIIIZZ(Integer.valueOf(this.g), "review_status");
            c944660aa5LIZIZ2.LIZ().LIZ();
            if (this.g != 1) {
                return;
            }
            this.g = 3;
            Spannable spannableLJII = C1596160rWt.LJII(c1481430oXq.f3393m, "", false);
            Spannable spannableLJII2 = C1596160rWt.LJII(c1481430oXq.n, "", false);
            this.n = c1481430oXq.x;
            final String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118e9b);
            Text text = c1481430oXq.q;
            if (text != null && !text.getPieces().isEmpty()) {
                strLJJIII = C1596160rWt.LJIIJ(c1481430oXq.q.getPieces().get(0), new C1587540rIz());
                ITextPiece iTextPiece = c1481430oXq.q.getPieces().get(0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJJIII);
                sb.append(String.format(Locale.CHINA, this.o, Long.valueOf(c1481430oXq.v)));
                iTextPiece.setStringValue(StringBuilderCache.release(sb));
            }
            getViewInterface().Bd(spannableLJII, spannableLJII2, C1596160rWt.LJII(c1481430oXq.q, "", false), C1596160rWt.LJII(c1481430oXq.r, "", false), c1481430oXq.w, c1481430oXq.x, c1481430oXq.v, c1481430oXq.LJIILJJIL());
            Disposable disposable2 = this.f;
            if (disposable2 == null || disposable2.isDisposed()) {
                Observable<Long> observableLJ2 = C1631590sS2.LJ(0L, c1481430oXq.v, 1000L, 1000L, TimeUnit.MILLISECONDS);
                C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                this.f = observableLJ2.compose(new C945080aal()).doOnComplete(new Action() { // from class: X.0o1x
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        C1461640o1v c1461640o1v = this.a;
                        String str2 = strLJJIII;
                        C1481430oXq c1481430oXq2 = c1481430oXq;
                        if (c1461640o1v.getViewInterface() != null) {
                            Text text2 = c1481430oXq2.q;
                            CharSequence charSequenceLJII = str2;
                            if (text2 != null) {
                                charSequenceLJII = str2;
                                if (text2.getPieces() != null) {
                                    charSequenceLJII = str2;
                                    if (!c1481430oXq2.q.getPieces().isEmpty()) {
                                        c1481430oXq2.q.getPieces().get(0).setStringValue(str2);
                                        charSequenceLJII = C1596160rWt.LJII(c1481430oXq2.q, "", false);
                                    }
                                }
                            }
                            if (charSequenceLJII != null) {
                                c1461640o1v.getViewInterface().Yp(charSequenceLJII, c1481430oXq2.w);
                            }
                        }
                    }
                }).subscribe(new Consumer() { // from class: X.0o1w
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        C1461640o1v c1461640o1v = this.a;
                        String str2 = strLJJIII;
                        C1481430oXq c1481430oXq2 = c1481430oXq;
                        Long l = (Long) obj;
                        if (c1461640o1v.getViewInterface() != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str2);
                            sb2.append(String.format(Locale.CHINA, c1461640o1v.o, Long.valueOf((c1481430oXq2.v - l.longValue()) - 1)));
                            String strRelease = StringBuilderCache.release(sb2);
                            Text text2 = c1481430oXq2.q;
                            CharSequence charSequenceLJII = strRelease;
                            if (text2 != null) {
                                charSequenceLJII = strRelease;
                                if (!text2.getPieces().isEmpty()) {
                                    ITextPiece iTextPiece2 = c1481430oXq2.q.getPieces().get(0);
                                    strRelease.toString();
                                    iTextPiece2.setStringValue(strRelease);
                                    charSequenceLJII = C1596160rWt.LJII(c1481430oXq2.q, "", false);
                                }
                            }
                            c1461640o1v.getViewInterface().il(charSequenceLJII);
                        }
                    }
                });
            }
            InterfaceC1447900nfl interfaceC1447900nfl3 = this.f3366m;
            if (interfaceC1447900nfl3 == null) {
                return;
            }
            interfaceC1447900nfl3.LIZIZ(true);
        }
    }

    public C1461640o1v(long j, InterfaceC1447900nfl interfaceC1447900nfl) {
        this.c = j;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LiveIllegalPresenter_<init>_mWeakHandler");
        this.d = weakHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11ae5f));
        sb.append("（%ds）");
        this.b = StringBuilderCache.release(sb);
        this.f3366m = interfaceC1447900nfl;
        this.o = C1621630sBy.LJJIII(R.string.__res_0x7f11ae56);
    }
}
