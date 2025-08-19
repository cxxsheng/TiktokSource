package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.freqctrl.MaxCountMinIntervalFcStrategy;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.freqctrl.NaturalDayCountFcStrategy;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.freqctrl.NoClickFcStrategy;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRV, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRV implements C0LRW {
    public final NoticeCount LIZ;
    public final List<C0LRW> LIZIZ;

    @Override // X.C0LRW
    public final void onClick() {
        Iterator<C0LRW> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onClick();
        }
    }

    @Override // X.C0LRW
    public final void onDegrade() {
        Iterator<C0LRW> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onDegrade();
        }
    }

    @Override // X.C0LRW
    public final void onShow() {
        Iterator<C0LRW> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onShow();
        }
    }

    @Override // X.C0LRW
    public final boolean canShow() {
        NoticeCount noticeCount;
        String str;
        String noticeName;
        while (true) {
            boolean z = true;
            for (C0LRW c0lrw : this.LIZIZ) {
                boolean zCanShow = c0lrw.canShow();
                if (!zCanShow && (noticeCount = this.LIZ) != null && !noticeCount.getFromLocal()) {
                    if (c0lrw instanceof NoClickFcStrategy) {
                        str = "not_click_limit";
                    } else if (c0lrw instanceof NaturalDayCountFcStrategy) {
                        str = "show_count_limit";
                    } else if (c0lrw instanceof MaxCountMinIntervalFcStrategy) {
                        str = "show_time_limit";
                    } else {
                        str = "";
                    }
                    C1D7R c1d7r = C1D7R.LIZ;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "frequency");
                    NoticeCount noticeCount2 = this.LIZ;
                    if (noticeCount2 != null) {
                        noticeName = noticeCount2.getNoticeName();
                    } else {
                        noticeName = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("notice_type", noticeName);
                    eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    c1d7r.LIZJ(mapBuilder);
                }
                if (!z || !zCanShow) {
                    z = false;
                }
            }
            return z;
        }
    }

    public C0LRV(int i, NoticeCount noticeCount, C0LRT wrapperConfig) {
        Intrinsics.checkNotNullParameter(wrapperConfig, "wrapperConfig");
        this.LIZ = noticeCount;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        if (wrapperConfig.LIZJ() != null && wrapperConfig.LIZJ().LJ()) {
            arrayList.add(new NoClickFcStrategy(i, wrapperConfig.LIZJ()));
        }
        if (wrapperConfig.LIZIZ() != null && wrapperConfig.LIZIZ().LIZJ()) {
            arrayList.add(new NaturalDayCountFcStrategy(i, wrapperConfig.LIZIZ()));
        }
        if (wrapperConfig.LIZ() != null && wrapperConfig.LIZ().LJ()) {
            arrayList.add(new MaxCountMinIntervalFcStrategy(i, wrapperConfig.LIZ()));
        }
    }
}
