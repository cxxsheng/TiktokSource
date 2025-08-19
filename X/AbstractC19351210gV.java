package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.contact.experiment.FeedContactPermissionCardDebugMode;
import com.ss.android.ugc.aweme.contact.experiment.FeedInsertContactPermissionCardFrequency;
import com.ss.android.ugc.aweme.contact.manager.FeedContactPermissionCardExitActionType;
import com.ss.android.ugc.aweme.contact.permission.delegate.ContactPermissionDelegate;
import com.ss.android.ugc.aweme.contact.ui.FeedContactPermissionCardPagerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10gV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19351210gV implements InterfaceC1682470tm6 {
    public AbstractC19351210gV() {
        C19343610fH.LIZIZ.LIZIZ().LJFF(null, new Observer() { // from class: X.10gZ
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    EventBusWrapper.post(new C19352310gg(0, (String) null, 6));
                    FeedContactPermissionCardExitActionType.Companion.getClass();
                    Iterator<T> it = C19351710ga.LIZIZ.iterator();
                    while (it.hasNext()) {
                        C19351810gb.LIZ((String) it.next());
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC1682470tm6
    public final Aweme LIZ() {
        Aweme aweme = new Aweme();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("contact_permission_card_");
        sb.append(UUID.randomUUID());
        aweme.setAid(StringBuilderCache.release(sb));
        aweme.setAwemeType(4010);
        return aweme;
    }

    @Override // X.InterfaceC1682470tm6
    public final boolean isEnable() {
        Lazy lazy = FeedInsertContactPermissionCardFrequency.LIZLLL;
        if (((Number) lazy.getValue()).longValue() > 0) {
            if (!AccountProxyService.userService().isLogin()) {
                C19351410gX.LIZ("isEnable: 用户未登录, return");
                return false;
            }
            if (PadCommonServiceImpl.LIZJ().isPad()) {
                C19351410gX.LIZ("isEnable: 当前是 pad, return");
                return false;
            }
            ContactPermissionDelegate.LIZ.getClass();
            if (C19440310us.LIZIZ()) {
                C19351410gX.LIZ("isEnable: Did & uid 均已授权, return");
                return false;
            }
            long jLIZIZ = C19350910gS.LIZIZ();
            long jCurrentTimeMillis = System.currentTimeMillis() - jLIZIZ;
            TimeUnit timeUnit = TimeUnit.DAYS;
            if (jCurrentTimeMillis <= timeUnit.toMillis(1L)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isEnable: 当天展示过冷启通讯录弹窗了,上次展示时间=");
                sb.append(RelationService.INSTANCE.getRelationUtils().LJI(jLIZIZ));
                sb.append(", return");
                C19351410gX.LIZ(StringBuilderCache.release(sb));
                Lazy lazy2 = FeedContactPermissionCardDebugMode.LIZ;
                return false;
            }
            long j = C19351810gb.LIZIZ().getLong("key_long_last_show_timestamp", 0L);
            if (System.currentTimeMillis() - j <= timeUnit.toMillis(((Number) lazy.getValue()).longValue())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isEnable: 距离上次展示时间不长, 上一次展示时间=");
                sb2.append(RelationService.INSTANCE.getRelationUtils().LJI(j));
                sb2.append(", return");
                C19351410gX.LIZ(StringBuilderCache.release(sb2));
            } else if (!C19351810gb.LIZJ("click_negative_btn") && !C19351810gb.LIZJ("directly_pass")) {
                return true;
            }
            Lazy lazy3 = FeedContactPermissionCardDebugMode.LIZ;
            return false;
        }
        C19351410gX.LIZ("isEnable: 实验未命中, return");
        return false;
    }

    @Override // X.InterfaceC1682470tm6
    public final FeedContactPermissionCardPagerView LIZJ(Context context, String eventType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new FeedContactPermissionCardPagerView(context, eventType);
    }
}
