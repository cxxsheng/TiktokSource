package com.bytedance.android.livesdk.interactivity.medialink.widget;

import X.C1627510sLS;
import X.C17JF;
import X.C17JG;
import X.C17JI;
import X.C17JW;
import X.C17L5;
import X.C17L8;
import X.C17LB;
import X.C183P;
import X.C183Q;
import X.C21049517Is;
import X.C21050317Ja;
import X.C21051717Jo;
import X.C293650BWe;
import X.C306500Bt7;
import X.InterfaceC1702506eq;
import X.InterfaceC21053217Kd;
import X.InterfaceC21056017Lf;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.interactivity.medialink.widget.presenter.MediaMultiLinkAudienceControlPresenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MediaMultiLinkAudienceControlWidget extends LiveWidget implements C17L8, InterfaceC21053217Kd {
    public MediaMultiLinkAudienceControlPresenter a;
    public AnchorLinkUserCenter b;
    public final C21050317Ja c = new C21051717Jo() { // from class: X.17Ja
        @Override // X.C21051717Jo, X.C17JX
        public final void LIZJ(int i, List<AnchorLinkUser> list) {
            if (list != null) {
                this.a.dataCenter.lambda$put$1("DATA_ANCHOR_LINK_USERS", list);
            }
        }
    };
    public final CompositeDisposable d = new CompositeDisposable();
    public long e;

    @Override // X.InterfaceC306520Bt9
    @Deprecated(message = "拆分空实现！ 勿用！ 全量后删除")
    public final void LLFF(int i, Runnable runnable, String reqSrc, boolean z) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a207";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC21053217Kd
    public final long getChannelId() {
        return this.e;
    }

    /* renamed from: com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAudienceControlWidget$onCreate$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<C17LB> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(0, C17LB.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [X.17LB] */
        @Override // kotlin.jvm.functions.Function0
        public final C17LB invoke() {
            return new C306500Bt7() { // from class: X.17LB
            };
        }
    }

    @Override // X.InterfaceC306520Bt9
    public final C17JI getLinkUserCenter() {
        AnchorLinkUserCenter anchorLinkUserCenter = this.b;
        if (anchorLinkUserCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinkUserCenter");
            return null;
        }
        return anchorLinkUserCenter;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.d.clear();
        MediaMultiLinkAudienceControlPresenter mediaMultiLinkAudienceControlPresenter = this.a;
        if (mediaMultiLinkAudienceControlPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            mediaMultiLinkAudienceControlPresenter = null;
        }
        mediaMultiLinkAudienceControlPresenter.detachView();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        ALogger.e("MediaLinkTracer", "MediaMultiLinkAudienceControlWidget onCreate");
        Object obj = this.dataCenter.get("data_room", (String) new Room());
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Room room = (Room) obj;
        AnchorLinkUserCenter anchorLinkUserCenter = null;
        if (room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoom");
            room = null;
        }
        MediaMultiLinkAudienceControlPresenter mediaMultiLinkAudienceControlPresenter = new MediaMultiLinkAudienceControlPresenter(room);
        this.a = mediaMultiLinkAudienceControlPresenter;
        mediaMultiLinkAudienceControlPresenter.attachView(this);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        AnchorLinkUserCenter anchorLinkUserCenter2 = new AnchorLinkUserCenter(dataCenter, new InterfaceC21056017Lf() { // from class: X.17Kw
            @Override // X.InterfaceC21056017Lf
            public final long getChannelId() {
                return this.LIZ.e;
            }
        }, 17);
        this.b = anchorLinkUserCenter2;
        anchorLinkUserCenter2.LIZIZ();
        AnchorLinkUserCenter anchorLinkUserCenter3 = this.b;
        if (anchorLinkUserCenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinkUserCenter");
        } else {
            anchorLinkUserCenter = anchorLinkUserCenter3;
        }
        anchorLinkUserCenter.LJ(this.c);
        Pair pairLIZ = C183P.LIZ(AnonymousClass2.INSTANCE);
        C306500Bt7 c306500Bt7 = (C306500Bt7) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c306500Bt7.b.LIZ(c306500Bt7, C306500Bt7.e[0])).LIZLLL(this);
        C183Q.LIZ(C306500Bt7.class, (C1627510sLS) pairLIZ.getFirst());
        ((C306500Bt7) pairLIZ.getFirst()).Zk1().LIZLLL(new C293650BWe(0));
        RxUtilKt.LIZIZ((Disposable) pairLIZ.getSecond(), this.d);
    }

    @Override // X.C17L8
    public final void Pu(long j, C17L5 reqSrc) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaMultiLinkAudienceControlWidget try load MultiLinkAudienceWidget ");
        sb.append(j);
        sb.append(" from ");
        sb.append(reqSrc);
        ALogger.e("MediaLinkTracer", StringBuilderCache.release(sb));
        this.e = j;
        C17JG.X2.getClass();
        C17JG c17jgLIZ = C21049517Is.LIZ();
        if (c17jgLIZ != null) {
            c17jgLIZ.ea(new C17JF(null, new C17JW(j, reqSrc), 1));
        }
    }
}
