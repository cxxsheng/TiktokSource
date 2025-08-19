package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.player.layout.LivePlayerLayoutContextObserver;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZOV, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZOV implements ILivePlayerLayoutManager {
    public final List<ILivePlayerLayoutManager> a;
    public final String b;
    public ILivePlayerLayoutManager c;
    public ILivePlayerPosition d;

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final String getLayoutName() {
        return "root";
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final boolean shouldDeal(String str, LivePlayerLayoutContext layoutContext) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        return true;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        return true;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void reset() {
        ALogger.i(this.b, "reset");
        ILivePlayerLayoutManager iLivePlayerLayoutManager = this.c;
        if (iLivePlayerLayoutManager != null) {
            iLivePlayerLayoutManager.reset();
        }
        this.c = null;
    }

    public C0ZOV(List<ILivePlayerLayoutManager> layoutManagerList) {
        Intrinsics.checkNotNullParameter(layoutManagerList, "layoutManagerList");
        this.a = layoutManagerList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_player_layout_root_layout:(");
        sb.append(hashCode());
        sb.append(')');
        this.b = StringBuilderCache.release(sb);
    }

    public final void LIZIZ(LivePlayerLayoutContext livePlayerLayoutContext) {
        ILivePlayerPosition iLivePlayerPosition = this.d;
        if (iLivePlayerPosition != null) {
            iLivePlayerPosition.setWidth(livePlayerLayoutContext.getContainerWidth());
            iLivePlayerPosition.setHeight(livePlayerLayoutContext.getContainerHeight());
            iLivePlayerPosition.setGravity(17);
            iLivePlayerPosition.setLeft(0);
            iLivePlayerPosition.setRight(0);
            iLivePlayerPosition.setBottom(0);
            iLivePlayerPosition.setGravity(1);
            iLivePlayerPosition.setTop(0);
            iLivePlayerPosition.setScaleX(1.0f);
            iLivePlayerPosition.setScaleY(1.0f);
            iLivePlayerPosition.setTranslationX(0.0f);
            iLivePlayerPosition.setTranslationY(0.0f);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void init(ILivePlayerPosition playPosition) {
        Intrinsics.checkNotNullParameter(playPosition, "playPosition");
        ALogger.i(this.b, "init");
        this.d = playPosition;
        if (!LivePlayerLayoutContextObserver.LIZ) {
            LivePlayerLayoutContextObserver.LIZ = true;
            LivePlayerLayoutContextObserver.LIZIZ = PadConfigUtils.LIZJ();
            LivePlayerLayoutContextObserver.LIZJ = FoldScreenUtils.LJFF();
        }
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
        for (ILivePlayerLayoutManager iLivePlayerLayoutManager : this.a) {
            if (iLivePlayerLayoutManager.shouldDeal(byteBuffer, layoutContext)) {
                if (Intrinsics.areEqual(iLivePlayerLayoutManager, this.c)) {
                    iLivePlayerLayoutManager.onLayout(byteBuffer, layoutContext, from);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("byte sei use current ");
                    sb.append(iLivePlayerLayoutManager.getLayoutName());
                    sb.append(" layout, from:");
                    sb.append(from);
                    ALogger.i("live_player_layout_root_layout", StringBuilderCache.release(sb));
                    return;
                }
                ILivePlayerLayoutManager iLivePlayerLayoutManager2 = this.c;
                if (iLivePlayerLayoutManager2 != null) {
                    iLivePlayerLayoutManager2.LIZ();
                }
                ILivePlayerLayoutManager iLivePlayerLayoutManager3 = this.c;
                if (iLivePlayerLayoutManager3 != null) {
                    iLivePlayerLayoutManager3.reset();
                }
                this.c = iLivePlayerLayoutManager;
                if (this.d != null) {
                    LIZIZ(layoutContext);
                    ILivePlayerPosition iLivePlayerPosition = this.d;
                    Intrinsics.checkNotNull(iLivePlayerPosition);
                    iLivePlayerLayoutManager.init(iLivePlayerPosition);
                    iLivePlayerLayoutManager.onLayout(byteBuffer, layoutContext, from);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("byte sei use new ");
                    sb2.append(iLivePlayerLayoutManager.getLayoutName());
                    sb2.append(" layout, from:");
                    sb2.append(from);
                    ALogger.i("live_player_layout_root_layout", StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("player position is null, from:");
                sb3.append(from);
                ALogger.i("live_player_layout_root_layout", StringBuilderCache.release(sb3));
                return;
            }
        }
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(String str, LivePlayerLayoutContext layoutContext, String from) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!TextUtils.isEmpty(str)) {
            LiveSeiUtil.INSTANCE.getClass();
            if (!LiveSeiUtil.LIZ(str, false)) {
                return;
            }
        }
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("root onLayout, from:");
        sb.append(from);
        sb.append(", childSize:");
        sb.append(this.a.size());
        sb.append(",sei:");
        sb.append(str);
        ALogger.i(str2, StringBuilderCache.release(sb));
        for (ILivePlayerLayoutManager iLivePlayerLayoutManager : this.a) {
            if (iLivePlayerLayoutManager.shouldDeal(str, layoutContext)) {
                if (Intrinsics.areEqual(iLivePlayerLayoutManager, this.c)) {
                    iLivePlayerLayoutManager.onLayout(str, layoutContext, from);
                    String str3 = this.b;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("string sei use current ");
                    sb2.append(iLivePlayerLayoutManager.getLayoutName());
                    sb2.append(" layout, from:");
                    sb2.append(from);
                    ALogger.i(str3, StringBuilderCache.release(sb2));
                    return;
                }
                ILivePlayerLayoutManager iLivePlayerLayoutManager2 = this.c;
                if (iLivePlayerLayoutManager2 != null) {
                    iLivePlayerLayoutManager2.LIZ();
                }
                ILivePlayerLayoutManager iLivePlayerLayoutManager3 = this.c;
                if (iLivePlayerLayoutManager3 != null) {
                    iLivePlayerLayoutManager3.reset();
                }
                this.c = iLivePlayerLayoutManager;
                if (this.d != null) {
                    LIZIZ(layoutContext);
                    ILivePlayerPosition iLivePlayerPosition = this.d;
                    Intrinsics.checkNotNull(iLivePlayerPosition);
                    iLivePlayerLayoutManager.init(iLivePlayerPosition);
                    iLivePlayerLayoutManager.onLayout(str, layoutContext, from);
                    String str4 = this.b;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("string sei use new ");
                    sb3.append(iLivePlayerLayoutManager.getLayoutName());
                    sb3.append(" layout, from:");
                    sb3.append(from);
                    ALogger.i(str4, StringBuilderCache.release(sb3));
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("player position is null, from:");
                sb4.append(from);
                ALogger.i("live_player_layout_root_layout", StringBuilderCache.release(sb4));
                return;
            }
        }
        String str5 = this.b;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("no layout manager deal, from:");
        sb5.append(from);
        ALogger.e(str5, StringBuilderCache.release(sb5));
    }
}
