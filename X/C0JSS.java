package X;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0JSS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JSS extends PopupWindow {
    public final List<C0JSZ> LIZ;
    public int LIZIZ;
    public int LIZJ;
    public View LIZLLL;
    public final View LJ;
    public final Activity LJFF;
    public long LJI;
    public boolean LJII;
    public int LJIIIIZZ;

    public final void LIZJ() {
        int i;
        int i2;
        if (!this.LJFF.isFinishing() && !this.LJFF.isDestroyed()) {
            try {
                LinearLayout linearLayout = new LinearLayout(this.LJFF.getApplicationContext());
                linearLayout.setBackgroundColor(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -1));
                this.LIZLLL = linearLayout;
                setContentView(linearLayout);
                i = 1;
                i2 = 0;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.keyboarddetect.KeyboardHeightProvider", "st", "java/lang/Throwable", ProfileManager.VERSION);
                AppBrandLogger.e("tmg_sample_KeyboardHeightProvider", th);
                try {
                    C477550IhK c477550IhK = new C477550IhK();
                    ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 5000);
                    ((ArrayMap) c477550IhK.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "KeyboardHeightProvider inflator fail");
                    JSONObject jSONObjectLIZ = c477550IhK.LIZ();
                    C477550IhK c477550IhK2 = new C477550IhK();
                    ((ArrayMap) c477550IhK2.LIZIZ).put("throwable", th.toString());
                    C486640Ivz.LIZ(null, null, "mp_start_error", jSONObjectLIZ, null, c477550IhK2.LIZ());
                    Thread.sleep(200L);
                    this.LJFF.finish();
                    i = 1;
                    i2 = 0;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.keyboarddetect.KeyboardHeightProvider", "st", "java/lang/Exception", ProfileManager.VERSION);
                    i = 1;
                    i2 = 0;
                    AppBrandLogger.e("tmg_sample_KeyboardHeightProvider", th);
                }
            }
            setSoftInputMode(21);
            setInputMethodMode(i);
            setWidth(i2);
            setHeight(-1);
            View view = this.LIZLLL;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0JSY
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        C0JSS c0jss = this.a;
                        if (c0jss.LIZLLL != null) {
                            c0jss.LIZIZ();
                        }
                    }
                });
            }
            if (!isShowing() && this.LJ.getWindowToken() != null) {
                setBackgroundDrawable(new ColorDrawable(i2));
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, this.LJ, i2, i2, i2);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.mi.me.m.keyboarddetect.KeyboardHeightProvider", "st", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.eWithThrowable("tmg_sample_KeyboardHeightProvider", "start", e2);
                }
            }
            this.LIZLLL.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.0JSV
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    C0JSS c0jss = this.LIZ;
                    if (c0jss.LJII) {
                        c0jss.LJII = false;
                        AppBrandLogger.d("tmg_sample_KeyboardHeightProvider", "needHandleOnGlobalLayout");
                        this.LIZ.LIZIZ();
                    }
                    return view2.onApplyWindowInsets(windowInsets);
                }
            });
        }
    }

    public final void LIZIZ() {
        int iLJI = C496360JRv.LJI(this.LJFF);
        if (DevicesUtil.tryCheckNotchInScreenInTop(this.LJFF) == DevicesUtil.NotchResult.RET_FAIL) {
            this.LJII = true;
            return;
        }
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.LIZLLL, rect);
        AppBrandLogger.d("tmg_sample_KeyboardHeightProvider", "popupView.getHeight() ", Integer.valueOf(this.LIZLLL.getHeight()), " rect top", Integer.valueOf(rect.top), " rect bottom", Integer.valueOf(rect.bottom), " screenHeight ", Integer.valueOf(iLJI));
        int i = ResUtils.getResources().getConfiguration().orientation;
        int iLIZLLL = (iLJI - rect.bottom) - C496360JRv.LIZLLL(this.LJFF);
        if (C19837212ch.LIZ()) {
            if (iLIZLLL == 0) {
                iLIZLLL = 120;
            } else if (Math.abs(iLIZLLL - this.LJIIIIZZ) < 20) {
                return;
            }
        } else if (Math.abs(iLIZLLL - this.LJIIIIZZ) < 20) {
            return;
        }
        AppBrandLogger.d("tmg_sample_KeyboardHeightProvider", "keyboardHeight ", Integer.valueOf(iLIZLLL), " mLastChangeHeight ", Integer.valueOf(this.LJIIIIZZ));
        if (this.LJIIIIZZ == Math.abs(iLIZLLL) && System.currentTimeMillis() - this.LJI < 100) {
            return;
        }
        this.LJIIIIZZ = Math.abs(iLIZLLL);
        if (i == 1) {
            this.LIZJ = iLIZLLL;
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                ((C0JSZ) it.next()).onKeyboardHeightChanged(iLIZLLL, i);
            }
        } else {
            this.LIZIZ = iLIZLLL;
            Iterator it2 = ((ArrayList) this.LIZ).iterator();
            while (it2.hasNext()) {
                ((C0JSZ) it2.next()).onKeyboardHeightChanged(iLIZLLL, i);
            }
        }
        this.LJI = System.currentTimeMillis();
    }

    public final void LIZ(C0JSZ c0jsz) {
        if (!((ArrayList) this.LIZ).contains(c0jsz)) {
            ((ArrayList) this.LIZ).add(c0jsz);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JSS(Activity activity) {
        super(activity);
        Window window = activity.getWindow();
        View viewFindViewById = (window == null || (viewFindViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) ? activity.findViewById(R.id.content) : viewFindViewById;
        this.LJFF = activity;
        this.LJ = viewFindViewById;
        this.LIZ = new ArrayList();
    }
}
