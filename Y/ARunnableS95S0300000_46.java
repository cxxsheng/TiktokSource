package Y;

import X.AbstractC2181241AId;
import X.AbstractC620810OGm;
import X.C10FM;
import X.C1AD3;
import X.C1AEI;
import X.C1AFJ;
import X.C1AFQ;
import X.C1AG5;
import X.C2179971ADg;
import X.C2180021ADl;
import X.C2180481AFf;
import X.C620800OGl;
import X.C621190OHy;
import X.InterfaceC2179991ADi;
import X.InterfaceC2180001ADj;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.paging.PageKeyedDataSource;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.fluent.lifecycle.FluentType;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.net.DataCallback;
import com.bytedance.ies.fluent2.net.FluentRepository;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ARunnableS95S0300000_46 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS95S0300000_46 aRunnableS95S0300000_46) {
        ((AbstractC2181241AId) aRunnableS95S0300000_46.l0).LJIILLIIL((C621190OHy) aRunnableS95S0300000_46.l1, (PageKeyedDataSource.LoadInitialCallback) aRunnableS95S0300000_46.l2);
    }

    public static final void run$4(ARunnableS95S0300000_46 aRunnableS95S0300000_46) {
        ((AbstractC2181241AId) aRunnableS95S0300000_46.l0).LJIILJJIL((AbstractC620810OGm) aRunnableS95S0300000_46.l2, (C620800OGl) aRunnableS95S0300000_46.l1);
    }

    public static final void run$0(ARunnableS95S0300000_46 aRunnableS95S0300000_46) {
        C2180021ADl this$0 = (C2180021ADl) aRunnableS95S0300000_46.l0;
        FluentRepository.Cache it = (FluentRepository.Cache) aRunnableS95S0300000_46.l1;
        C2179971ADg callback = (C2179971ADg) aRunnableS95S0300000_46.l2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "$it");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        this$0.getClass();
        try {
            it.loadCacheData(callback);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.flu6.dat3.flu2", "init$lambda-7$lambda-6", "java/lang/Throwable", ProfileManager.VERSION);
            DataCallback.DefaultImpls.onError$default(callback, th, false, 2, null);
        }
    }

    public static final void run$2(ARunnableS95S0300000_46 aRunnableS95S0300000_46) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aRunnableS95S0300000_46.l0;
        C1AFJ this$0 = (C1AFJ) aRunnableS95S0300000_46.l1;
        C1AFQ observer = (C1AFQ) aRunnableS95S0300000_46.l2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "$lifecycleOwner");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(observer, "$observer");
        if (lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            this$0.LJI(observer);
            lifecycleOwner.getLifecycle().addObserver(new C1AEI(lifecycleOwner, this$0, observer));
        }
    }

    public static final void run$1(ARunnableS95S0300000_46 aRunnableS95S0300000_46) {
        InterfaceC2180001ADj interfaceC2180001ADj;
        final RequestType requestType = (RequestType) aRunnableS95S0300000_46.l0;
        final C2180021ADl this$0 = (C2180021ADl) aRunnableS95S0300000_46.l1;
        InterfaceC2179991ADi repository = (InterfaceC2179991ADi) aRunnableS95S0300000_46.l2;
        Intrinsics.checkNotNullParameter(requestType, "$requestType");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(repository, "$repository");
        if (C1AD3.LIZ[requestType.ordinal()] == 1) {
            interfaceC2180001ADj = new C2180021ADl<Item, Response, RequestParam>.c(this$0) { // from class: X.1ADf
                public final /* synthetic */ C2180021ADl<Item, Response, RequestParam> LJFF;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    this.LJFF = this$0;
                }

                @Override // X.C2180021ADl.c, com.bytedance.ies.fluent2.net.BaseDataCallback
                public final void onDataLoad(Response response) {
                    boolean z;
                    LogConfig<Item> logConfig = this.LJFF.LIZJ;
                    if (logConfig != 0) {
                        if (response == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        logConfig.LIZ("FluentDataSource", Intrinsics.stringPlus("分段加载获取到数据，本次数据是否为空(response is null): ", Boolean.valueOf(z)));
                    }
                    synchronized (this.LJFF) {
                        super.onDataLoad(response);
                    }
                }

                @Override // X.C2180021ADl.c, X.InterfaceC2180001ADj
                public final void onError(Throwable th, boolean z) {
                    LogConfig<Item> logConfig = this.LJFF.LIZJ;
                    if (logConfig != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("分段加载失败，是否展示错误态(showError): ");
                        sb.append(z);
                        sb.append("，具体异常: ");
                        sb.append(Log.getStackTraceString(th));
                        logConfig.LIZ("FluentDataSource", StringBuilderCache.release(sb));
                    }
                    synchronized (this.LJFF) {
                        super.onError(th, z);
                    }
                }
            };
        } else {
            interfaceC2180001ADj = new InterfaceC2180001ADj<Response>(this$0, requestType) { // from class: X.1ADd
                public final RequestType LIZ;
                public Response LIZIZ;
                public final C1ADR LIZJ;
                public boolean LIZLLL;
                public boolean LJ;
                public final /* synthetic */ C2180021ADl<Item, Response, RequestParam> LJFF;

                @Override // com.bytedance.ies.fluent2.net.BaseDataCallback
                public final void showLoading() {
                    this.LJFF.LIZJ(this.LIZ).LJ(new C1ADO(new C1ADF(this.LIZ), null, this.LIZJ, false));
                }

                @Override // com.bytedance.ies.fluent2.net.BaseDataCallback
                public final void onDataLoad(Response response) {
                    boolean z;
                    boolean z2 = false;
                    if (!this.LJ && response != null) {
                        List listConvert = this.LJFF.LIZ.convert(response);
                        C2180021ADl<Item, Response, RequestParam> c2180021ADl = this.LJFF;
                        List listLIZ = c2180021ADl.LJFF.LIZ(this.LIZ, listConvert, response, null, c2180021ADl.LIZJ);
                        LogConfig<Item> logConfig = this.LJFF.LIZJ;
                        if (logConfig != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("分段加载获取到数据，本次数据是否为空(list.isNullOrEmpty): ");
                            if (listLIZ != null && !listLIZ.isEmpty()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            sb.append(z);
                            sb.append("，type: ");
                            sb.append(this.LIZ);
                            logConfig.LIZ("FluentDataSource", StringBuilderCache.release(sb));
                        }
                        if (listLIZ != null && !listLIZ.isEmpty()) {
                            this.LIZLLL = true;
                            RequestType requestType2 = this.LIZ;
                            if (requestType2 == RequestType.APPEND) {
                                this.LJFF.LJFF.LIZJ(requestType2, listLIZ, 1);
                            } else {
                                this.LJFF.LJFF.LIZJ(requestType2, listLIZ, 2);
                            }
                        }
                        this.LIZIZ = response;
                        return;
                    }
                    LogConfig<Item> logConfig2 = this.LJFF.LIZJ;
                    if (logConfig2 != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("分段加载获取到数据，本次数据是否为空(response is null): ");
                        if (response == null) {
                            z2 = true;
                        }
                        sb2.append(z2);
                        sb2.append("，type: ");
                        sb2.append(this.LIZ);
                        logConfig2.LIZ("FluentDataSource", StringBuilderCache.release(sb2));
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(requestType, "requestType");
                    this.LJFF = this$0;
                    this.LIZ = requestType;
                    this.LIZJ = new C1ADR();
                    this$0.LJIIIIZZ.LJ(Boolean.TRUE);
                }

                @Override // X.InterfaceC2180001ADj
                public final void onError(Throwable th, boolean z) {
                    if (this.LJ) {
                        return;
                    }
                    this.LJ = true;
                    LogConfig<Item> logConfig = this.LJFF.LIZJ;
                    if (logConfig != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("分段加载失败，是否展示错误态(showError): ");
                        sb.append(z);
                        sb.append("，type: ");
                        sb.append(this.LIZ);
                        sb.append("，具体异常: ");
                        sb.append(Log.getStackTraceString(th));
                        logConfig.LIZ("FluentDataSource", StringBuilderCache.release(sb));
                    }
                    if (!z) {
                        if (!this.LJ) {
                            this.LJ = true;
                            LogConfig<Item> logConfig2 = this.LJFF.LIZJ;
                            if (logConfig2 != 0) {
                                logConfig2.LIZ("FluentDataSource", Intrinsics.stringPlus("分段加载成功，type: ", this.LIZ));
                            }
                            Response response = this.LIZIZ;
                            if (response != null && this.LIZLLL) {
                                C2180031ADm<Item, Response, RequestParam> c2180031ADm = this.LJFF.LJFF;
                                RequestType requestType2 = this.LIZ;
                                Intrinsics.checkNotNull(response);
                                c2180031ADm.LJFF(requestType2, response);
                                this.LJFF.LIZJ(this.LIZ).LJ(new C1ADO(new C1ADH(this.LIZ), null, this.LIZJ, false));
                            } else {
                                this.LJFF.LIZJ(this.LIZ).LJ(new C1ADO(new C1ADG(this.LIZ), null, this.LIZJ, false));
                            }
                            this.LJFF.LJIIIIZZ.LJ(Boolean.FALSE);
                            this.LJFF.LJIIL = false;
                        }
                    } else {
                        Response response2 = this.LIZIZ;
                        if (response2 != null) {
                            this.LJFF.LJFF.LJFF(RequestType.REFRESH, response2);
                        }
                        this.LJFF.LIZJ(this.LIZ).LJ(new C1ADO(new C1ADJ(this.LIZ, th), null, this.LIZJ, false));
                        this.LJFF.LJIIIIZZ.LJ(Boolean.FALSE);
                    }
                    this.LJFF.LJIIL = false;
                }
            };
        }
        try {
            repository.LIZIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.flu6.dat3.flu2", "wrapLoadMultiData$lambda-10", "java/lang/Throwable", ProfileManager.VERSION);
            interfaceC2180001ADj.onError(th, false);
        }
    }

    public static final void run$5(ARunnableS95S0300000_46 aRunnableS95S0300000_46) {
        Function function;
        List<Runnable> list;
        RecyclerView.ViewHolder childViewHolder;
        Integer numValueOf;
        RecyclerView recyclerView = (RecyclerView) aRunnableS95S0300000_46.l0;
        PagedList<?> pagedList = (PagedList) aRunnableS95S0300000_46.l1;
        C1AG5 this$0 = (C1AG5) aRunnableS95S0300000_46.l2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (recyclerView.getChildCount() > 0 && pagedList != null && (!pagedList.isEmpty())) {
            if ((this$0.b.LJIILJJIL instanceof C10FM) && (childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(recyclerView.getChildCount() - 1))) != null && (numValueOf = Integer.valueOf(childViewHolder.getAdapterPosition())) != null) {
                pagedList.LJIIL(Math.max(0, Math.min(numValueOf.intValue(), pagedList.size() - 1)));
            }
            if (this$0.b.LJIILIIL instanceof C10FM) {
                pagedList.LJIIL(0);
            }
        }
        this$0.d.LJFF(pagedList, this$0);
        C2180481AFf<Item, ?, ?> c2180481AFf = this$0.a;
        if ((!((ArrayList) c2180481AFf.LJII).isEmpty()) && pagedList != null) {
            synchronized (c2180481AFf) {
                list = c2180481AFf.LJII;
                c2180481AFf.LJII = new ArrayList();
            }
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        if (this$0.a.LJ == FluentType.SHARED && (function = this$0.c) != null) {
            Intrinsics.checkNotNull(function);
            this$0.LLLLJI(function);
            this$0.c = null;
        }
    }

    public ARunnableS95S0300000_46(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
