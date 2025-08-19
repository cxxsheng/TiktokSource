package X;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.announce.AnnouncementVideo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.182D, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C182D extends RecyclerView.ViewHolder {
    public final HSImageView a;
    public final CheckBox b;
    public AnnouncementVideo c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C182D(View itemView, final Set<Long> selectedVideoItemIds, final Function0<Unit> videoSelectChangeAction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(selectedVideoItemIds, "selectedVideoItemIds");
        Intrinsics.checkNotNullParameter(videoSelectChangeAction, "videoSelectChangeAction");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        HSImageView hSImageView = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dib);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = checkBox;
        TimonTransmit.android_view_View_post(hSImageView, new Runnable() { // from class: X.182E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.a.a, rect);
                rect.top -= UtilityKotlinExtentionsKt.LJIIJ(30);
                rect.left -= UtilityKotlinExtentionsKt.LJIIJ(30);
                rect.right += UtilityKotlinExtentionsKt.LJIIJ(30);
                rect.bottom += UtilityKotlinExtentionsKt.LJIIJ(30);
                this.a.a.setTouchDelegate(new TouchDelegate(rect, this.a.b));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.182C
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                C182D c182d = this.a;
                AnnouncementVideo announcementVideo = c182d.c;
                if (announcementVideo != null) {
                    Set<Long> set = selectedVideoItemIds;
                    Function0<Unit> function0 = videoSelectChangeAction;
                    if (!compoundButton.isPressed()) {
                        return;
                    }
                    if (z && set.size() >= 10) {
                        c182d.b.setChecked(false);
                        ToastUtil.centerToast("仅可选择未挂载贴纸的最近10个作品");
                        return;
                    }
                    announcementVideo.selected = z;
                    if (z) {
                        set.add(Long.valueOf(announcementVideo.itemId));
                        function0.invoke();
                        return;
                    }
                    Iterator<Long> it = set.iterator();
                    while (it.hasNext()) {
                        long jLongValue = it.next().longValue();
                        if (jLongValue == announcementVideo.itemId) {
                            set.remove(Long.valueOf(jLongValue));
                            function0.invoke();
                            return;
                        }
                    }
                }
            }
        });
    }
}
