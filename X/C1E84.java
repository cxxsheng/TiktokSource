package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.model.live.LiveClearScreenMode;
import com.bytedance.android.ec.model.live.LiveScreenMoveMode;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveClearScreenHelper;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1E84, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E84 {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final List<LiveClearScreenMode> LJ;
    public final List<LiveScreenMoveMode> LJFF;
    public final List<String> LJI;
    public final C1E83 LJII;
    public final FragmentManager LJIIIIZZ;

    public static String LIZLLL(Fragment fragment) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Reflection.getOrCreateKotlinClass(fragment.getClass()).getSimpleName());
        sb.append('@');
        sb.append(fragment.hashCode());
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(boolean z) {
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            Object liveSettingValue = EComABUtils.getLiveSettingValue("ec_live_list_panel_event_open_animator_duration", 300L);
            Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
            long jLongValue = ((Number) liveSettingValue).longValue();
            Object liveSettingValue2 = EComABUtils.getLiveSettingValue("ec_live_list_panel_event_close_animator_duration", 200L);
            Intrinsics.checkNotNullExpressionValue(liveSettingValue2, "getLiveSettingValue(...)");
            long jLongValue2 = ((Number) liveSettingValue2).longValue();
            Object liveSettingValue3 = EComABUtils.getLiveSettingValue("ec_live_list_panel_event_sync_notify", Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(liveSettingValue3, "getLiveSettingValue(...)");
            iAdapterService.notifyPanelEventByLiveCard(z, (int) ((ECDisplayUtils.LIZ(this.LIZ) * 73) / 100.0f), jLongValue, jLongValue2, ((Boolean) liveSettingValue3).booleanValue());
        }
    }

    public final void LIZIZ(Fragment f, LiveClearScreenMode clearScreenMode, LiveScreenMoveMode screenMoveMode) {
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(clearScreenMode, "clearScreenMode");
        Intrinsics.checkNotNullParameter(screenMoveMode, "screenMoveMode");
        String strLIZLLL = LIZLLL(f);
        if (!((ArrayList) this.LJI).contains(strLIZLLL)) {
            return;
        }
        ((ArrayList) this.LJI).remove(strLIZLLL);
        if (this.LIZLLL && clearScreenMode != LiveClearScreenMode.CLEAR_SCREEN_MODE_NONE) {
            ((ArrayList) this.LJ).remove(clearScreenMode);
            LiveClearScreenMode liveClearScreenMode = LiveClearScreenMode.CLEAR_SCREEN_MODE_HALF;
            if (clearScreenMode == liveClearScreenMode) {
                if (((ArrayList) this.LJ).isEmpty()) {
                    ECLiveClearScreenHelper.LIZ(4, this.LIZIZ, this.LIZJ);
                }
            } else {
                if (!((ArrayList) this.LJ).contains(LiveClearScreenMode.CLEAR_SCREEN_MODE_FULL)) {
                    if (((ArrayList) this.LJ).contains(liveClearScreenMode)) {
                        ECLiveClearScreenHelper.LIZ(3, this.LIZIZ, this.LIZJ);
                    } else {
                        ECLiveClearScreenHelper.LIZ(5, this.LIZIZ, this.LIZJ);
                    }
                }
            }
        }
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_ENABLE_CARD_ADAPTATION() == 1 && screenMoveMode != LiveScreenMoveMode.LIVE_SCREEN_MOVE_NONE) {
            ((ArrayList) this.LJFF).remove(screenMoveMode);
            if (((ArrayList) this.LJFF).isEmpty()) {
                LIZ(false);
            }
        }
    }

    public final void LIZJ(Fragment f, LiveClearScreenMode clearScreenMode, LiveScreenMoveMode screenMoveMode) {
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(clearScreenMode, "clearScreenMode");
        Intrinsics.checkNotNullParameter(screenMoveMode, "screenMoveMode");
        String strLIZLLL = LIZLLL(f);
        if (((ArrayList) this.LJI).contains(strLIZLLL)) {
            return;
        }
        ((ArrayList) this.LJI).add(strLIZLLL);
        if (this.LIZLLL && clearScreenMode != LiveClearScreenMode.CLEAR_SCREEN_MODE_NONE) {
            LiveClearScreenMode liveClearScreenMode = LiveClearScreenMode.CLEAR_SCREEN_MODE_HALF;
            if (clearScreenMode == liveClearScreenMode) {
                if (((ArrayList) this.LJ).isEmpty()) {
                    ECLiveClearScreenHelper.LIZ(1, this.LIZIZ, this.LIZJ);
                }
            } else {
                if (!((ArrayList) this.LJ).contains(LiveClearScreenMode.CLEAR_SCREEN_MODE_FULL)) {
                    if (((ArrayList) this.LJ).contains(liveClearScreenMode)) {
                        ECLiveClearScreenHelper.LIZ(2, this.LIZIZ, this.LIZJ);
                    } else {
                        ECLiveClearScreenHelper.LIZ(6, this.LIZIZ, this.LIZJ);
                    }
                }
            }
            ((ArrayList) this.LJ).add(clearScreenMode);
        }
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_ENABLE_CARD_ADAPTATION() == 1 && screenMoveMode != LiveScreenMoveMode.LIVE_SCREEN_MOVE_NONE) {
            if (((ArrayList) this.LJFF).isEmpty()) {
                LIZ(true);
            }
            ((ArrayList) this.LJFF).add(screenMoveMode);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1E83, androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks] */
    public C1E84(Context context, String str, String str2, boolean z) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
        ?? r3 = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.1E83
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentResumed(FragmentManager fm, Fragment f) {
                InterfaceC356450DrU interfaceC356450DrU;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentResumed(fm, f);
                this.a.getClass();
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveHover");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fragment ");
                sb.append(f.getClass().getSimpleName());
                sb.append(" resume");
                eCLoggerTag.i(StringBuilderCache.release(sb));
                if ((f instanceof InterfaceC356450DrU) && (interfaceC356450DrU = (InterfaceC356450DrU) f) != null) {
                    this.a.LIZJ(f, interfaceC356450DrU.liveClearScreenModeOnHover(), interfaceC356450DrU.liveScreenMoveModeOnHover());
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
                InterfaceC356450DrU interfaceC356450DrU;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentViewDestroyed(fm, f);
                this.a.getClass();
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveHover");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fragment ");
                sb.append(f.getClass().getSimpleName());
                sb.append(" view destroyed");
                eCLoggerTag.i(StringBuilderCache.release(sb));
                if ((f instanceof InterfaceC356450DrU) && (interfaceC356450DrU = (InterfaceC356450DrU) f) != null) {
                    this.a.LIZIZ(f, interfaceC356450DrU.liveClearScreenModeOnHover(), interfaceC356450DrU.liveScreenMoveModeOnHover());
                }
            }
        };
        this.LJII = r3;
        FragmentManager supportFragmentManager = 0;
        supportFragmentManager = 0;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        }
        this.LJIIIIZZ = supportFragmentManager;
        ECLogService.INSTANCE.tag("LiveHover").i("Register fragmentLifecycleCallback");
        if (supportFragmentManager != 0) {
            supportFragmentManager.registerFragmentLifecycleCallbacks(r3, false);
        }
    }
}
