package X;

import Y.AConsumerS102S0100000_15;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0Q7F, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q7F implements InterfaceC1480980oX7 {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ C0Q7A b;

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onCustomEmojiPicked(String str, int i) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onCustomPanelPicked(String str, String str2, String str3) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onError(String str) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onVipEmojiTemplatePicked(Drawable drawable, String str) {
    }

    @Override // X.InterfaceC1480980oX7
    public final void onCanceled() {
        this.b.e = false;
    }

    public C0Q7F(C0Q7A c0q7a, FragmentActivity fragmentActivity) {
        this.b = c0q7a;
        this.a = fragmentActivity;
    }

    @Override // X.InterfaceC1480980oX7
    public final void onPicked(String str, String str2, IThemeShowArea iThemeShowArea, C0QAJ c0qaj, int i) {
        C0Q7A c0q7a;
        IRoom iRoom;
        C0Q7G c0q7g;
        if (!new File(str).exists()) {
            String str3 = C0Q7A.V;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ugc background don't exists in path ");
            sb.append(str);
            ALogger.e(str3, StringBuilderCache.release(sb));
            return;
        }
        if (i == -1 || (iRoom = (c0q7a = this.b).b) == null || (c0q7g = c0q7a.y) == null) {
            return;
        }
        c0q7g.LJIIL(this.a, iRoom.getRoomId(), str, iThemeShowArea, i, c0qaj);
        HashMap map = new HashMap();
        map.put("event_page", "live_take_detail");
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_upload_select_click", map, IRoom.class);
        this.b.H.add(Observable.timer(1L, TimeUnit.SECONDS).subscribe(new AConsumerS102S0100000_15(this, 112)));
    }
}
