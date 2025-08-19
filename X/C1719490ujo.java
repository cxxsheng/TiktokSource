package X;

import Y.ACallableS421S0100000_34;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent;
import com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupNoticeIntensifyRequest;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ujo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719490ujo {
    public final String LIZ;
    public final Context LIZIZ;
    public final InjectionAware LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public C1719500ujp LJIIJ;
    public GroupNoticeIntensifyRequest LJIIJJI;
    public final Lazy LJIIL;

    public final void LIZIZ() {
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        Single.fromCallable(new ACallableS421S0100000_34(this, 34)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<InfoOtherResponse>() { // from class: X.0ujn
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LIZLLL = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("query fans group info error ");
                sb.append(e);
                IMLog.i("FansGroupInfo", StringBuilderCache.release(sb));
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(InfoOtherResponse response) {
                C1719280ujT c1719280ujTLIZ;
                LiveDataComponent liveDataComponent;
                GroupChatComponent.GroupChatLiveDatas groupChatLiveDatas;
                LiveData liveData;
                Intrinsics.checkNotNullParameter(response, "response");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("conversation/info/other, response###\n ");
                sb.append(response);
                IMLog.i(StringBuilderCache.release(sb));
                C1719490ujo c1719490ujo = this.a;
                if (c1719490ujo.LJII) {
                    c1719490ujo.LJII = false;
                }
                if (c1719490ujo.LJIIIIZZ) {
                    c1719490ujo.LJIIIIZZ = false;
                }
                if (c1719490ujo.LJI) {
                    c1719490ujo.LJI = false;
                    c1719490ujo.LJFF = -1L;
                }
                if (c1719490ujo.LJIIIIZZ) {
                    c1719490ujo.LJIIIIZZ = false;
                    c1719490ujo.LJIIJ = null;
                }
                ((LiveData) c1719490ujo.LJIIL.getValue()).setValue(response);
                Context context = c1719490ujo.LIZIZ;
                if ((context instanceof FragmentActivity) && context != null && (c1719280ujTLIZ = C1711330uWe.LIZ(context)) != null && (liveDataComponent = (LiveDataComponent) c1719280ujTLIZ.LJIILJJIL(GroupChatComponent.class)) != null && (groupChatLiveDatas = (GroupChatComponent.GroupChatLiveDatas) liveDataComponent.LJIJ()) != null && (liveData = (LiveData) groupChatLiveDatas.LIZIZ.getValue()) != null) {
                    liveData.setValue(Boolean.TRUE);
                }
                this.a.LIZLLL = false;
            }
        });
    }

    public C1719490ujo(String groupId, FragmentActivity context, InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.LIZ = groupId;
        this.LIZIZ = context;
        this.LIZJ = injectionAware;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(423));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0ujp] */
    public final void LIZ(int i, long j, long j2, boolean z) {
        long j3;
        this.LJIIIIZZ = true;
        ?? r2 = new Object() { // from class: X.0ujp
            public static final /* synthetic */ int LJ = 0;

            @SerializedName("pull_type")
            public Long LIZ = 0L;

            @SerializedName("milestone_type")
            public Long LIZIZ = 0L;

            @SerializedName("read_index_v1")
            public Long LIZJ = 0L;

            @SerializedName("read_index_v2")
            public Long LIZLLL = 0L;

            public final String toString() {
                return GsonUtil.LJIIJJI(this);
            }

            public final void LIZ(Long l) {
                this.LIZIZ = l;
            }

            public final void LIZIZ(Long l) {
                this.LIZ = l;
            }

            public final void LIZJ(Long l) {
                this.LIZJ = l;
            }

            public final void LIZLLL(Long l) {
                this.LIZLLL = l;
            }
        };
        if (z) {
            j3 = 0L;
        } else {
            j3 = 1L;
        }
        r2.LIZIZ(j3);
        r2.LIZ(Long.valueOf(i));
        if (j != -1) {
            r2.LIZJ(Long.valueOf(j / 1000));
        }
        if (j2 != -1) {
            r2.LIZLLL(Long.valueOf(j2));
        }
        this.LJIIJ = r2;
    }
}
