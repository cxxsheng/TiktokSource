package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.view.View;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickRecordWidget;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.live.IQuickRecordPopupWindow;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07f9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1959207f9 extends C0ZYR implements InterfaceC1770506po, WeakHandler.IHandler {
    public final Context a;
    public final DataCenter b;
    public final View c;
    public final boolean d;
    public final InterfaceC1959907fG e;
    public IQuickRecordPopupWindow f;
    public final int[] g;
    public final Lazy h;
    public long i;
    public boolean j;

    public abstract void LJII(long j);

    @Override // X.InterfaceC1770506po
    public void onActivityResult(int i, int i2, Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0ZYR
    public void LIZJ() {
        ALogger.i("QuickRecordBasePresenter", "audioClose");
    }

    @Override // X.C0ZYR
    public final void LJFF(int i) {
        ALogger.i("QuickRecordBasePresenter", "audioRelease");
    }

    @Override // X.InterfaceC1770506po
    public void LIZ(long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            LJII(j);
        } else {
            LJI(j, "android.permission.WRITE_EXTERNAL_STORAGE");
        }
    }

    public final void LJIIIZ(boolean z) {
        C06XK c06xkProvideVSPlayerViewControlService;
        InterfaceC1772606q9 interfaceC1772606q9LIZ = C1767306pI.LIZ();
        if (interfaceC1772606q9LIZ != null && (c06xkProvideVSPlayerViewControlService = interfaceC1772606q9LIZ.provideVSPlayerViewControlService(this.b)) != null) {
            c06xkProvideVSPlayerViewControlService.setVisibilityStatus(z);
        }
        AnonymousClass0701.LJIIZILJ().LIZJ(!z);
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj;
        Uri uri;
        Integer numValueOf;
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if (obj instanceof Uri) {
            uri = (Uri) obj;
        } else {
            uri = null;
        }
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null && numValueOf.intValue() == 499) {
            if (uri == null) {
                ToastUtil.centerToast(R.string.__res_0x7f11a442);
            } else {
                this.a.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri));
            }
        }
    }

    public void LJIIIIZZ(final ILiveRecordService.RecordStatus status) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIL;
        C07JV c07jvLJIJI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIL2;
        Intrinsics.checkNotNullParameter(status, "status");
        View view = this.c;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07fC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass0701.LJIIZILJ().LIZIZ(status);
                }
            });
        }
        if (!C2308711FIk.LIZ) {
            if (status == ILiveRecordService.RecordStatus.READY) {
                this.b.lambda$put$1("data_screen_record_is_open", Boolean.TRUE);
            } else if (status == ILiveRecordService.RecordStatus.FINISH) {
                this.b.lambda$put$1("data_screen_record_is_open", Boolean.FALSE);
            }
        }
        if (status != ILiveRecordService.RecordStatus.READY && status != ILiveRecordService.RecordStatus.RECORDING) {
            if (status == ILiveRecordService.RecordStatus.FINISH && (c07jvLJIJI = AnonymousClass0701.LJIJI(this.b, null)) != null && (interfaceC1162204ZtLJIL2 = c07jvLJIJI.LJIL()) != null) {
                interfaceC1162204ZtLJIL2.setValue(Boolean.FALSE);
                return;
            }
            return;
        }
        C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(this.b, null);
        if (c07jvLJIJI2 == null || (interfaceC1162204ZtLJIL = c07jvLJIJI2.LJIL()) == null) {
            return;
        }
        interfaceC1162204ZtLJIL.setValue(Boolean.TRUE);
    }

    public final void LJI(final long j, String... permissions) {
        Activity activity;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Context context = this.a;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            if (C197309121o.LJ(activity, (String[]) Arrays.copyOf(permissions, permissions.length))) {
                LJII(j);
            } else {
                SettingKey<Boolean> settingKey = C0WW3.LIZ;
                new C21244117y8(activity).LIZIZ(new InterfaceC1774330wAG() { // from class: X.07fB
                    @Override // X.InterfaceC1774330wAG
                    public final void LIZ(String... permissions2) {
                        Intrinsics.checkNotNullParameter(permissions2, "permissions");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("permission denied ");
                        sb.append(GsonProtectorUtils.toJson(GsonHelper.get(), permissions2));
                        ALogger.i("QuickRecordBasePresenter", StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC1774330wAG
                    public final void LIZJ(String... permissions2) {
                        Intrinsics.checkNotNullParameter(permissions2, "permissions");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("permission granted ");
                        sb.append(GsonProtectorUtils.toJson(GsonHelper.get(), permissions2));
                        ALogger.i("QuickRecordBasePresenter", StringBuilderCache.release(sb));
                        final AbstractC1959207f9 abstractC1959207f9 = this.LIZ;
                        View view = abstractC1959207f9.c;
                        if (view != null) {
                            final long j2 = j;
                            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07fE
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    abstractC1959207f9.LJII(j2);
                                }
                            });
                        }
                    }
                }, null, TokenCert.Companion.with("bpea-live_quick_record_request_permission"), (String[]) Arrays.copyOf(permissions, permissions.length));
            }
        }
    }

    @Override // X.C0ZYR
    public void LJ(ByteBuffer[] byteBufferArr, int i, long j) {
        ALogger.d("QuickRecordBasePresenter", "audioProcess");
    }

    @Override // X.C0ZYR
    public void LIZLLL(int i, int i2, int i3, int i4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audioOpen samplerate:");
        sb.append(i);
        sb.append(" channels:");
        sb.append(i2);
        sb.append(" format:");
        sb.append(i4);
        ALogger.i("QuickRecordBasePresenter", StringBuilderCache.release(sb));
        InterfaceC1958407f1 interfaceC1958407f1LJIIL = AnonymousClass0701.LJIIL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("samplerate", String.valueOf(i));
        linkedHashMap.put("channels", String.valueOf(i2));
        linkedHashMap.put("duration", String.valueOf(i3));
        linkedHashMap.put("format", String.valueOf(i4));
        linkedHashMap.put("solution", AnonymousClass0701.LJIILL().LIZ());
        interfaceC1958407f1LJIIL.logQuickRecordAudioOpen(linkedHashMap);
    }

    public AbstractC1959207f9(Context context, DataCenter dataCenter, View anchorView, boolean z, LandscapeQuickRecordWidget listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = context;
        this.b = dataCenter;
        this.c = anchorView;
        this.d = z;
        this.e = listener;
        this.g = new int[2];
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 251));
    }
}
