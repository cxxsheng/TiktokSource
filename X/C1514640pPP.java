package X;

import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.utils.RifleEventCenter;
import com.bytedance.ies.android.rifle.utils.RiflePreloadViewTags;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0pPP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1514640pPP extends BaseBulletService implements InterfaceC1514660pPR {
    @Override // X.InterfaceC1514660pPR
    public final void LJJLIIIJ() {
        ThreadUtils.LIZIZ().execute(new Runnable() { // from class: X.0pPO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RifleEventCenter.LIZLLL.getClass();
                RifleEventCenter rifleEventCenterLIZ = C1515000pPz.LIZ();
                EventType eventType = EventType.PRELOAD_VIEWS;
                this.a.getClass();
                rifleEventCenterLIZ.LIZ(eventType, new C1514650pPQ(MapsKt__MapsKt.mapOf(TuplesKt.to(RiflePreloadViewTags.TAG_RIFLE_ROOT_CONTAINER.getTag(), new int[]{R.layout.__res_0x7f0d2ce4}), TuplesKt.to(RiflePreloadViewTags.TAG_RIFLE_CONTAINER_FRAGMENT.getTag(), new int[]{R.layout.__res_0x7f0d05cb}), TuplesKt.to(RiflePreloadViewTags.TAG_RIFLE_TITLE_BAR.getTag(), new int[]{R.layout.__res_0x7f0d2cec}), TuplesKt.to(RiflePreloadViewTags.TAG_RIFLE_BROWSER_POPUP_LAYOUT.getTag(), new int[]{R.layout.__res_0x7f0d2ce3}), TuplesKt.to(RiflePreloadViewTags.TAG_RIFLE_LAYOUT_DEFAULT_VIEW.getTag(), new int[]{R.layout.__res_0x7f0d2ce9, R.layout.__res_0x7f0d2ce8, R.layout.__res_0x7f0d2ce7}), TuplesKt.to(RiflePreloadViewTags.TAG_RIFLE_LAYOUT_ICON_BUTTON.getTag(), new int[]{R.layout.__res_0x7f0d2cea}))));
            }
        });
    }
}
