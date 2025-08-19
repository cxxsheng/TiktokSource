package Y;

import X.C0IQ9;
import X.C0XEV;
import X.C0XEY;
import X.C0XG0;
import X.C0XGO;
import X.C0XGQ;
import X.C0XGR;
import X.C0XGS;
import X.C0XGT;
import X.C0XGU;
import X.C0XGV;
import X.C1BQX;
import X.C829490WZc;
import X.C830190Wak;
import X.C830200Wal;
import X.C830210Wam;
import X.C830220Wan;
import X.C831060Wc9;
import X.C831100WcD;
import X.C849740XEz;
import X.C849800XFf;
import X.InterfaceC829820Wa9;
import X.InterfaceC849650XEq;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.e;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.h;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.k;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.l;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.m;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.n;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.o;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.p;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.component.collect.MyCollectComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.RecentlyHistoryComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUser;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUsersComponent;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AConsumerS32S0110000_20 implements Consumer {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS32S0110000_20 aConsumerS32S0110000_20, Object obj) {
        boolean z;
        View viewLJJJJLI;
        ViewGroup viewGroup;
        MyCollectComponent myCollectComponent = (MyCollectComponent) aConsumerS32S0110000_20.l0;
        T t2 = ((C0IQ9) obj).LIZ;
        if (t2 == 0) {
            z = true;
        } else {
            z = false;
        }
        myCollectComponent.A = z;
        if (z) {
            myCollectComponent.LJJJZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("drop data by sidebar closed, from cache:");
            sb.append(aConsumerS32S0110000_20.z1);
            ALog.i("MyCollectComponent", StringBuilderCache.release(sb));
            return;
        }
        List<C831060Wc9> list = (List) t2;
        if (list == null) {
            return;
        }
        if (aConsumerS32S0110000_20.z1 || !myCollectComponent.r.a.isEmpty() || (((viewLJJJJLI = myCollectComponent.LJJJJLI()) != null && viewLJJJJLI.getVisibility() == 0) || list.size() <= 0)) {
            View viewLJJJJLI2 = myCollectComponent.LJJJJLI();
            if (viewLJJJJLI2 != null) {
                viewLJJJJLI2.setVisibility(0);
            }
            C849800XFf c849800XFf = myCollectComponent.f;
            if (c849800XFf != null) {
                c849800XFf.LIZ(true);
            }
        } else {
            View viewLJJJJLI3 = myCollectComponent.LJJJJLI();
            if ((viewLJJJJLI3 instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJJJJLI3) != null) {
                if (list.size() > myCollectComponent.z) {
                    myCollectComponent.LJJJJZI(295, viewGroup, new ALambdaS851S0100000_20(myCollectComponent, 748));
                } else {
                    myCollectComponent.LJJJJZI(172, viewGroup, new ALambdaS851S0100000_20(myCollectComponent, 749));
                }
            }
        }
        myCollectComponent.r.a = list;
        AsyncListDiffer<C831060Wc9> asyncListDiffer = myCollectComponent.x;
        if (asyncListDiffer == null) {
            return;
        }
        asyncListDiffer.submitList(list);
    }

    public static final void accept$3(AConsumerS32S0110000_20 aConsumerS32S0110000_20, Object obj) {
        boolean z;
        boolean z2;
        View viewLJJJJLI;
        ViewGroup viewGroup;
        C0IQ9 c0iq9 = (C0IQ9) obj;
        RecentlyHistoryComponent recentlyHistoryComponent = (RecentlyHistoryComponent) aConsumerS32S0110000_20.l0;
        if (c0iq9.LIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        recentlyHistoryComponent.x = z;
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = recentlyHistoryComponent.LJJIII();
        if (interfaceC829820Wa9LJJIII != null && !interfaceC829820Wa9LJJIII.LJIILIIL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            RecentlyHistoryComponent recentlyHistoryComponent2 = (RecentlyHistoryComponent) aConsumerS32S0110000_20.l0;
            if (recentlyHistoryComponent2.x) {
                recentlyHistoryComponent2.LJJJLZIJ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("drop data by sidebar closed, from cache:");
            sb.append(aConsumerS32S0110000_20.z1);
            ALog.i("RecentlyHistoryComponent", StringBuilderCache.release(sb));
            return;
        }
        RecentlyHistoryComponent recentlyHistoryComponent3 = (RecentlyHistoryComponent) aConsumerS32S0110000_20.l0;
        if (recentlyHistoryComponent3.x) {
            View viewLJJJJLI2 = recentlyHistoryComponent3.LJJJJLI();
            if (viewLJJJJLI2 != null && viewLJJJJLI2.getVisibility() == 0) {
                ((RecentlyHistoryComponent) aConsumerS32S0110000_20.l0).LJJJLZIJ();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("quit by empty(or less then min) data, from cache:");
            sb2.append(aConsumerS32S0110000_20.z1);
            ALog.i("RecentlyHistoryComponent", StringBuilderCache.release(sb2));
            return;
        }
        List<C831100WcD> list = (List) c0iq9.LIZ;
        if (list != null) {
            if (aConsumerS32S0110000_20.z1 || !recentlyHistoryComponent3.r.a.isEmpty() || (((viewLJJJJLI = recentlyHistoryComponent3.LJJJJLI()) != null && viewLJJJJLI.getVisibility() == 0) || list.size() <= 0)) {
                View viewLJJJJLI3 = recentlyHistoryComponent3.LJJJJLI();
                if (viewLJJJJLI3 != null) {
                    viewLJJJJLI3.setVisibility(0);
                }
                C849800XFf c849800XFf = recentlyHistoryComponent3.f;
                if (c849800XFf != null) {
                    c849800XFf.LIZ(true);
                }
            } else {
                View viewLJJJJLI4 = recentlyHistoryComponent3.LJJJJLI();
                if ((viewLJJJJLI4 instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJJJJLI4) != null) {
                    if (list.size() > 3) {
                        recentlyHistoryComponent3.LJJJJZI(295, viewGroup, new ALambdaS851S0100000_20(recentlyHistoryComponent3, 763));
                    } else {
                        recentlyHistoryComponent3.LJJJJZI(172, viewGroup, new ALambdaS851S0100000_20(recentlyHistoryComponent3, 764));
                    }
                }
            }
            recentlyHistoryComponent3.r.a = list;
            AsyncListDiffer<C831100WcD> asyncListDiffer = recentlyHistoryComponent3.C;
            if (asyncListDiffer != null) {
                asyncListDiffer.submitList(list);
            }
        }
        RecentlyHistoryComponent recentlyHistoryComponent4 = (RecentlyHistoryComponent) aConsumerS32S0110000_20.l0;
        recentlyHistoryComponent4.LJJL(recentlyHistoryComponent4.r.getItemCount(), aConsumerS32S0110000_20.z1);
    }

    public static final void accept$4(AConsumerS32S0110000_20 aConsumerS32S0110000_20, Object obj) {
        boolean z;
        ViewGroup viewGroup;
        int i;
        C0IQ9 c0iq9 = (C0IQ9) obj;
        RecentlyUsersComponent recentlyUsersComponent = (RecentlyUsersComponent) aConsumerS32S0110000_20.l0;
        int i2 = 1;
        if (c0iq9.LIZ != 0 && SettingServiceImpl.LIZ().hasFrequentlyVisitedPermission()) {
            z = false;
        } else {
            z = true;
        }
        recentlyUsersComponent.y = z;
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = ((RecentlyUsersComponent) aConsumerS32S0110000_20.l0).LJJIII();
        if (interfaceC829820Wa9LJJIII != null && !interfaceC829820Wa9LJJIII.LJIILIIL()) {
            RecentlyUsersComponent recentlyUsersComponent2 = (RecentlyUsersComponent) aConsumerS32S0110000_20.l0;
            if (recentlyUsersComponent2.y) {
                recentlyUsersComponent2.LJJJZ();
                return;
            }
            return;
        }
        List<RecentlyUser> list = (List) c0iq9.LIZ;
        if (list != null) {
            boolean z2 = aConsumerS32S0110000_20.z1;
            RecentlyUsersComponent recentlyUsersComponent3 = (RecentlyUsersComponent) aConsumerS32S0110000_20.l0;
            if (SettingServiceImpl.LIZ().hasFrequentlyVisitedPermission()) {
                if (!z2 && recentlyUsersComponent3.r.a.isEmpty() && !recentlyUsersComponent3.LJJJJLL() && list.size() > 0) {
                    View viewLJJJJLI = recentlyUsersComponent3.LJJJJLI();
                    if ((viewLJJJJLI instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJJJJLI) != null) {
                        int size = list.size();
                        if (HomeSideBarUiStyle.LIZ()) {
                            int i3 = recentlyUsersComponent3.A;
                            int i4 = size / i3;
                            if (size % i3 <= 0) {
                                i2 = 0;
                            }
                            i = ((i4 + i2) * 90) + 60;
                        } else if (size > recentlyUsersComponent3.A) {
                            i = 215;
                        } else {
                            i = 132;
                        }
                        recentlyUsersComponent3.LJJJJZI(i, viewGroup, new ALambdaS851S0100000_20(recentlyUsersComponent3, 769));
                    }
                } else {
                    recentlyUsersComponent3.LJJJLIIL(null, Boolean.TRUE);
                    C849800XFf c849800XFf = recentlyUsersComponent3.f;
                    if (c849800XFf != null) {
                        c849800XFf.LIZ(true);
                    }
                }
                recentlyUsersComponent3.r.a = list;
                AsyncListDiffer<RecentlyUser> asyncListDiffer = recentlyUsersComponent3.G;
                if (asyncListDiffer != null) {
                    asyncListDiffer.submitList(list);
                }
            }
        }
        RecentlyUsersComponent recentlyUsersComponent4 = (RecentlyUsersComponent) aConsumerS32S0110000_20.l0;
        recentlyUsersComponent4.LJJJLZIJ(recentlyUsersComponent4.r.a, aConsumerS32S0110000_20.z1);
    }

    public static final void accept$2(AConsumerS32S0110000_20 aConsumerS32S0110000_20, Object obj) {
        boolean z;
        View viewLJJJJLI;
        ViewGroup viewGroup;
        int i;
        int i2;
        List<C830200Wal> listLJFF;
        List<C830200Wal> listLJFF2;
        FrameLayout frameLayout;
        C830210Wam c830210Wam;
        String strLJ;
        List<C830200Wal> listLJFF3;
        C830210Wam c830210Wam2;
        List<C830200Wal> listLJFF4;
        C830200Wal c830200Wal;
        View viewInflate;
        DuxTextView duxTextView;
        View viewLJJJJLI2;
        C0IQ9 c0iq9 = (C0IQ9) obj;
        RecommendGameComponent recommendGameComponent = (RecommendGameComponent) aConsumerS32S0110000_20.l0;
        T t2 = c0iq9.LIZ;
        int i3 = 0;
        if (t2 == 0) {
            z = true;
        } else {
            z = false;
        }
        recommendGameComponent.A = z;
        DuxTextView duxTextView2 = null;
        if (t2 == 0) {
            if (recommendGameComponent.LJJJZ()) {
                if (((RecommendGameComponent) aConsumerS32S0110000_20.l0).r.a.isEmpty() && ((viewLJJJJLI2 = ((RecommendGameComponent) aConsumerS32S0110000_20.l0).LJJJJLI()) == null || viewLJJJJLI2.getVisibility() != 0)) {
                    View viewLJJJJLI3 = ((RecommendGameComponent) aConsumerS32S0110000_20.l0).LJJJJLI();
                    if (viewLJJJJLI3 != null) {
                        viewLJJJJLI3.setVisibility(0);
                    }
                    C849800XFf c849800XFf = ((RecommendGameComponent) aConsumerS32S0110000_20.l0).f;
                    if (c849800XFf != null) {
                        c849800XFf.LIZ(true);
                    }
                }
                RecommendGameComponent recommendGameComponent2 = (RecommendGameComponent) aConsumerS32S0110000_20.l0;
                recommendGameComponent2.A = false;
                recommendGameComponent2.r.a.clear();
                recommendGameComponent2.r.notifyDataSetChanged();
                if (recommendGameComponent2.F == null) {
                    ViewStub viewStub = recommendGameComponent2.D;
                    if (viewStub != null) {
                        viewInflate = viewStub.inflate();
                    } else {
                        viewInflate = null;
                    }
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
                    FrameLayout frameLayout2 = (FrameLayout) viewInflate;
                    recommendGameComponent2.F = frameLayout2;
                    if (frameLayout2 != null) {
                        duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.ho__res_0x7f0a35a7);
                    } else {
                        duxTextView = null;
                    }
                    if (duxTextView instanceof DuxTextView) {
                        duxTextView2 = duxTextView;
                    }
                    recommendGameComponent2.E = duxTextView2;
                    if (duxTextView2 != null) {
                        duxTextView2.setPadding(0, DuxUnitExtensionKt.dp2px(24), 0, DuxUnitExtensionKt.dp2px(8));
                    }
                    DuxTextView duxTextView3 = recommendGameComponent2.E;
                    if (duxTextView3 != null) {
                        duxTextView3.requestLayout();
                    }
                }
                FrameLayout frameLayout3 = recommendGameComponent2.F;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(0);
                }
                C830210Wam c830210Wam3 = recommendGameComponent2.G;
                if (c830210Wam3 == null || (listLJFF3 = c830210Wam3.LJFF()) == null || listLJFF3.size() != 1 ? (c830210Wam = recommendGameComponent2.G) == null || (strLJ = c830210Wam.LJ()) == null : (c830210Wam2 = recommendGameComponent2.G) == null || (listLJFF4 = c830210Wam2.LJFF()) == null || (c830200Wal = listLJFF4.get(0)) == null || (strLJ = c830200Wal.LIZ()) == null) {
                    strLJ = "";
                }
                if (strLJ.length() > 17) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) strLJ.subSequence(0, 17));
                    sb.append("...");
                    strLJ = StringBuilderCache.release(sb);
                }
                DuxTextView duxTextView4 = recommendGameComponent2.E;
                if (duxTextView4 != null) {
                    duxTextView4.setText(strLJ);
                    return;
                }
                return;
            }
            InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = ((RecommendGameComponent) aConsumerS32S0110000_20.l0).LJJIII();
            if (interfaceC829820Wa9LJJIII != null && !interfaceC829820Wa9LJJIII.LJIILIIL()) {
                ((RecommendGameComponent) aConsumerS32S0110000_20.l0).LJJL();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("drop data by sidebar closed, from cache:");
                sb2.append(aConsumerS32S0110000_20.z1);
                ALog.i("RecommendGameComponent", StringBuilderCache.release(sb2));
                return;
            }
        }
        List<C0XEY> list = (List) c0iq9.LIZ;
        if (list != null) {
            RecommendGameComponent recommendGameComponent3 = (RecommendGameComponent) aConsumerS32S0110000_20.l0;
            boolean z2 = aConsumerS32S0110000_20.z1;
            if (recommendGameComponent3.LJJJZ() && list.size() > 0 && (frameLayout = recommendGameComponent3.F) != null) {
                frameLayout.setVisibility(8);
            }
            if (z2 || !recommendGameComponent3.r.a.isEmpty() || (((viewLJJJJLI = recommendGameComponent3.LJJJJLI()) != null && viewLJJJJLI.getVisibility() == 0) || list.size() <= 0)) {
                View viewLJJJJLI4 = recommendGameComponent3.LJJJJLI();
                if (viewLJJJJLI4 != null) {
                    viewLJJJJLI4.setVisibility(0);
                }
                C849800XFf c849800XFf2 = recommendGameComponent3.f;
                if (c849800XFf2 != null) {
                    c849800XFf2.LIZ(true);
                }
            } else {
                View viewLJJJJLI5 = recommendGameComponent3.LJJJJLI();
                if ((viewLJJJJLI5 instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJJJJLI5) != null) {
                    int size = list.size();
                    if (HomeSideBarUiStyle.LIZ()) {
                        C830210Wam c830210Wam4 = recommendGameComponent3.G;
                        if (c830210Wam4 != null && (listLJFF2 = c830210Wam4.LJFF()) != null && listLJFF2.size() > 0) {
                            i3 = 52;
                        }
                        if (size > 3) {
                            i = 184;
                        } else {
                            i = 90;
                        }
                        i2 = i3 + 49;
                    } else {
                        C830210Wam c830210Wam5 = recommendGameComponent3.G;
                        if (c830210Wam5 != null && (listLJFF = c830210Wam5.LJFF()) != null && listLJFF.size() > 0) {
                            i3 = 52;
                        }
                        if (size > 3) {
                            i = 162;
                        } else {
                            i = 79;
                        }
                        i2 = i3 + 52;
                    }
                    recommendGameComponent3.LJJJJZI(i2 + i, viewGroup, new ALambdaS851S0100000_20(recommendGameComponent3, 761));
                }
            }
            recommendGameComponent3.r.a = list;
            AsyncListDiffer<C0XEY> asyncListDiffer = recommendGameComponent3.f12682J;
            if (asyncListDiffer != null) {
                asyncListDiffer.submitList(list);
            }
        }
        ((RecommendGameComponent) aConsumerS32S0110000_20.l0).LJJLIIIIJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$0(AConsumerS32S0110000_20 aConsumerS32S0110000_20, Object obj) {
        List listLIZ;
        boolean z;
        List listLIZ2;
        ViewGroup viewGroup;
        int i;
        int i2;
        int i3;
        List<C830190Wak> listLJFF;
        int i4;
        boolean z2;
        int i5;
        List<C830190Wak> listLJFF2;
        boolean z3;
        List<C0XGO> listLIZJ;
        Integer numValueOf;
        C0XGV c0xgvLIZLLL;
        String strLIZJ;
        ViewPager2 viewPager2;
        boolean z4;
        String strLIZIZ;
        int i6;
        ViewGroup viewGroup2;
        int i7;
        int i8;
        FrameLayout frameLayout;
        C830220Wan c830220Wan;
        String strLJ;
        List<C830190Wak> listLJFF3;
        C830220Wan c830220Wan2;
        List<C830190Wak> listLJFF4;
        C830190Wak c830190Wak;
        View viewInflate;
        DuxTextView duxTextView;
        C0IQ9 c0iq9 = (C0IQ9) obj;
        RecentlyUseAppsComponent recentlyUseAppsComponent = (RecentlyUseAppsComponent) aConsumerS32S0110000_20.l0;
        C0XEV c0xev = (C0XEV) c0iq9.LIZ;
        String string = null;
        DuxTextView duxTextView2 = null;
        if (c0xev != null) {
            listLIZ = c0xev.LIZ();
        } else {
            listLIZ = null;
        }
        if (listLIZ == null) {
            z = true;
        } else {
            z = false;
        }
        recentlyUseAppsComponent.D = z;
        RecentlyUseAppsComponent recentlyUseAppsComponent2 = (RecentlyUseAppsComponent) aConsumerS32S0110000_20.l0;
        if (recentlyUseAppsComponent2.D) {
            recentlyUseAppsComponent2.x = null;
        }
        C0XEV c0xev2 = (C0XEV) c0iq9.LIZ;
        if (c0xev2 != null) {
            listLIZ2 = c0xev2.LIZ();
        } else {
            listLIZ2 = null;
        }
        if (listLIZ2 == null) {
            if (((RecentlyUseAppsComponent) aConsumerS32S0110000_20.l0).LJJJZ()) {
                if (((RecentlyUseAppsComponent) aConsumerS32S0110000_20.l0).r.a.isEmpty() && !((RecentlyUseAppsComponent) aConsumerS32S0110000_20.l0).LJJJJLL()) {
                    ((RecentlyUseAppsComponent) aConsumerS32S0110000_20.l0).LJJJLIIL(null, Boolean.TRUE);
                    C849800XFf c849800XFf = ((RecentlyUseAppsComponent) aConsumerS32S0110000_20.l0).f;
                    if (c849800XFf != null) {
                        c849800XFf.LIZ(true);
                    }
                }
                RecentlyUseAppsComponent recentlyUseAppsComponent3 = (RecentlyUseAppsComponent) aConsumerS32S0110000_20.l0;
                recentlyUseAppsComponent3.D = false;
                recentlyUseAppsComponent3.r.a.clear();
                recentlyUseAppsComponent3.r.notifyDataSetChanged();
                if (recentlyUseAppsComponent3.I == null) {
                    ViewStub viewStub = recentlyUseAppsComponent3.G;
                    if (viewStub != null) {
                        viewInflate = viewStub.inflate();
                    } else {
                        viewInflate = null;
                    }
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
                    FrameLayout frameLayout2 = (FrameLayout) viewInflate;
                    recentlyUseAppsComponent3.I = frameLayout2;
                    if (frameLayout2 != null) {
                        duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.ho__res_0x7f0a35a7);
                    } else {
                        duxTextView = null;
                    }
                    if (duxTextView instanceof DuxTextView) {
                        duxTextView2 = duxTextView;
                    }
                    recentlyUseAppsComponent3.H = duxTextView2;
                    if (duxTextView2 != null) {
                        duxTextView2.setPadding(0, DuxUnitExtensionKt.dp2px(24), 0, DuxUnitExtensionKt.dp2px(8));
                    }
                    DuxTextView duxTextView3 = recentlyUseAppsComponent3.H;
                    if (duxTextView3 != null) {
                        duxTextView3.requestLayout();
                    }
                }
                FrameLayout frameLayout3 = recentlyUseAppsComponent3.I;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(0);
                }
                C830220Wan c830220Wan3 = recentlyUseAppsComponent3.Q;
                if (c830220Wan3 == null || (listLJFF3 = c830220Wan3.LJFF()) == null || listLJFF3.size() != 1 ? (c830220Wan = recentlyUseAppsComponent3.Q) == null || (strLJ = c830220Wan.LJ()) == null : (c830220Wan2 = recentlyUseAppsComponent3.Q) == null || (listLJFF4 = c830220Wan2.LJFF()) == null || (c830190Wak = listLJFF4.get(0)) == null || (strLJ = c830190Wak.LIZ()) == null) {
                    strLJ = "";
                }
                if (strLJ.length() > 17) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) strLJ.subSequence(0, 17));
                    sb.append("...");
                    strLJ = StringBuilderCache.release(sb);
                }
                DuxTextView duxTextView4 = recentlyUseAppsComponent3.H;
                if (duxTextView4 != null) {
                    duxTextView4.setText(strLJ);
                    return;
                }
                return;
            }
            InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = ((RecentlyUseAppsComponent) aConsumerS32S0110000_20.l0).LJJIII();
            if (interfaceC829820Wa9LJJIII != null && !interfaceC829820Wa9LJJIII.LJIILIIL()) {
                ((RecentlyUseAppsComponent) aConsumerS32S0110000_20.l0).LJJLIIIJILLIZJL();
                C1BQX c1bqx = C1BQX.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("drop data by sidebar closed, from cache:");
                sb2.append(aConsumerS32S0110000_20.z1);
                c1bqx.LIZLLL("RecentlyAppsComponent", StringBuilderCache.release(sb2));
                return;
            }
        }
        C0XG0 c0xg0 = (C0XG0) c0iq9.LIZ;
        if (c0xg0 != null) {
            RecentlyUseAppsComponent recentlyUseAppsComponent4 = (RecentlyUseAppsComponent) aConsumerS32S0110000_20.l0;
            boolean z5 = aConsumerS32S0110000_20.z1;
            List<C0XGS> listLIZ3 = c0xg0.LIZ();
            if (listLIZ3 == null) {
                listLIZ3 = CollectionsKt__CollectionsKt.emptyList();
            }
            int size = listLIZ3.size();
            if (recentlyUseAppsComponent4.LJJJZ() && size > 0 && (frameLayout = recentlyUseAppsComponent4.I) != null) {
                frameLayout.setVisibility(8);
            }
            recentlyUseAppsComponent4.r.a = listLIZ3;
            C0XGQ c0xgq = recentlyUseAppsComponent4.f11260O;
            c0xgq.getClass();
            if (listLIZ3.isEmpty()) {
                c0xgq.LIZ.LJI(null);
            } else {
                ArrayList arrayList = new ArrayList();
                for (C0XGS c0xgs : listLIZ3) {
                    C0XGT c0xgt = new C0XGT();
                    c0xgt.LIZIZ(c0xgs.LIZ());
                    c0xgt.LJ(c0xgs.LJFF());
                    c0xgt.LIZJ(c0xgs.LIZJ());
                    c0xgt.LIZJ(c0xgs.LIZJ());
                    arrayList.add(c0xgt);
                }
                c0xgq.LIZ.LJI(arrayList);
            }
            AsyncListDiffer<C0XGS> asyncListDiffer = recentlyUseAppsComponent4.Z;
            if (asyncListDiffer != null) {
                asyncListDiffer.submitList(listLIZ3, new k(recentlyUseAppsComponent4));
            }
            if (recentlyUseAppsComponent4.U == 0) {
                if (z5) {
                    i8 = 1;
                } else {
                    i8 = 2;
                }
                recentlyUseAppsComponent4.U = i8;
            }
            if (recentlyUseAppsComponent4.L != null) {
                Context contextRequireContext = recentlyUseAppsComponent4.a.LIZ.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                boolean z6 = recentlyUseAppsComponent4.a.LIZIZ;
                List<C0XGS> listLIZ4 = c0xg0.LIZ();
                if (listLIZ4 != null && !listLIZ4.isEmpty()) {
                    z3 = false;
                    listLIZJ = c0xg0.LIZJ();
                } else {
                    z3 = true;
                    listLIZJ = null;
                }
                C1BQX c1bqx2 = C1BQX.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("highValueList size: ");
                if (listLIZJ != null) {
                    numValueOf = Integer.valueOf(listLIZJ.size());
                } else {
                    numValueOf = null;
                }
                sb3.append(numValueOf);
                c1bqx2.LIZLLL("RecentlyAppsComponent", StringBuilderCache.release(sb3));
                if (z3) {
                    c0xgvLIZLLL = null;
                } else {
                    c0xgvLIZLLL = c0xg0.LIZLLL();
                }
                recentlyUseAppsComponent4.P = c0xgvLIZLLL;
                if (c0xgvLIZLLL != null) {
                    strLIZJ = c0xgvLIZLLL.LIZJ();
                } else {
                    strLIZJ = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(strLIZJ)) {
                    if (strLIZJ == null) {
                        strLIZJ = recentlyUseAppsComponent4.E;
                    }
                    recentlyUseAppsComponent4.E = strLIZJ;
                }
                C0XGQ c0xgq2 = recentlyUseAppsComponent4.f11260O;
                c0xgq2.getClass();
                if (listLIZJ != null && !listLIZJ.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (C0XGO c0xgo : listLIZJ) {
                        C0XGR c0xgr = new C0XGR();
                        c0xgr.LIZJ(c0xgo.LIZ());
                        c0xgr.LJFF(c0xgo.LJFF());
                        c0xgr.LJ(c0xgo.LJ());
                        arrayList2.add(c0xgr);
                    }
                    c0xgq2.LIZ.LJ(arrayList2);
                } else {
                    c0xgq2.LIZ.LJ(null);
                }
                C0XGQ c0xgq3 = recentlyUseAppsComponent4.f11260O;
                if (c0xgvLIZLLL == null) {
                    c0xgq3.LIZ.LJFF(null);
                } else {
                    c0xgq3.getClass();
                    C0XGU c0xgu = new C0XGU();
                    c0xgu.LIZJ(c0xgvLIZLLL.LIZIZ());
                    c0xgu.LIZIZ(c0xgvLIZLLL.LIZ());
                    c0xgq3.LIZ.LJFF(c0xgu);
                }
                if (recentlyUseAppsComponent4.f11259J == null) {
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(contextRequireContext);
                    InterfaceC849650XEq<C829490WZc> interfaceC849650XEq = recentlyUseAppsComponent4.L;
                    if (interfaceC849650XEq instanceof ViewGroup) {
                        viewGroup2 = (ViewGroup) interfaceC849650XEq;
                    } else {
                        viewGroup2 = null;
                    }
                    ViewPager2 viewPager22 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d15b0, viewGroup2, false), R.id._41z_res_0x7f0ac90e);
                    recentlyUseAppsComponent4.f11259J = viewPager22;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager22, 0);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                    RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.setItemPrefetchEnabled(false);
                    }
                    recyclerView.setItemAnimator(null);
                    viewPager22.setUserInputEnabled(true);
                    InterfaceC849650XEq<C829490WZc> interfaceC849650XEq2 = recentlyUseAppsComponent4.L;
                    if (interfaceC849650XEq2 != null) {
                        Intrinsics.checkNotNull(viewPager22);
                        interfaceC849650XEq2.LLLIL(viewPager22, "");
                    }
                    C849740XEz c849740XEz = new C849740XEz();
                    recentlyUseAppsComponent4.M = c849740XEz;
                    c849740XEz.LLLLJI(C0XGO.class, new e(recentlyUseAppsComponent4.LJJIII(), z6, new l(recentlyUseAppsComponent4)));
                    ViewPager2 viewPager23 = recentlyUseAppsComponent4.f11259J;
                    if (viewPager23 != null) {
                        if (z6) {
                            i7 = R.drawable.__res_0x7f0824bf;
                        } else {
                            i7 = R.drawable.__res_0x7f0824c0;
                        }
                        viewPager23.setBackground(AppCompatResources.getDrawable(contextRequireContext, i7));
                    }
                    ViewPager2 viewPager24 = recentlyUseAppsComponent4.f11259J;
                    if (viewPager24 != null) {
                        viewPager24.setAdapter(recentlyUseAppsComponent4.M);
                    }
                    AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder((DiffUtil.ItemCallback) recentlyUseAppsComponent4.P0.getValue());
                    builder.setBackgroundThreadExecutor(ThreadPoolHelper.getIOExecutor());
                    AsyncDifferConfig asyncDifferConfigBuild = builder.build();
                    Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
                    recentlyUseAppsComponent4.L0 = new AsyncListDiffer<>(new AdapterListUpdateCallback(c849740XEz), asyncDifferConfigBuild);
                    ViewPager2 viewPager25 = recentlyUseAppsComponent4.f11259J;
                    if (viewPager25 != null) {
                        viewPager25.registerOnPageChangeCallback(new m(recentlyUseAppsComponent4));
                    }
                    C1BQX.LIZIZ.LIZLLL("RecentlyAppsComponent", "create highValuePager");
                }
                if (listLIZJ != null && !listLIZJ.isEmpty()) {
                    if (recentlyUseAppsComponent4.V == 0) {
                        if (z5) {
                            i6 = 1;
                        } else {
                            i6 = 2;
                        }
                        recentlyUseAppsComponent4.V = i6;
                    }
                    ViewPager2 viewPager26 = recentlyUseAppsComponent4.f11259J;
                    if (viewPager26 != null) {
                        viewPager26.setVisibility(0);
                    }
                    if (listLIZJ.size() > 1) {
                        List<C0XGO> listPlus = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt___CollectionsKt.last((List) listLIZJ)), (Iterable) listLIZJ), (Iterable) CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt___CollectionsKt.first((List) listLIZJ)));
                        AsyncListDiffer<C0XGO> asyncListDiffer2 = recentlyUseAppsComponent4.L0;
                        if (asyncListDiffer2 != null) {
                            asyncListDiffer2.submitList(listPlus, new o(recentlyUseAppsComponent4, listPlus));
                        }
                    } else {
                        AsyncListDiffer<C0XGO> asyncListDiffer3 = recentlyUseAppsComponent4.L0;
                        if (asyncListDiffer3 != null) {
                            asyncListDiffer3.submitList(listLIZJ, new p(recentlyUseAppsComponent4, listLIZJ));
                        }
                        TransmitHandler transmitHandler = recentlyUseAppsComponent4.N;
                        if (transmitHandler != null) {
                            QmiHandler.removeMessages2(transmitHandler, 1);
                        }
                    }
                } else {
                    List<C0XGO> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    AsyncListDiffer<C0XGO> asyncListDiffer4 = recentlyUseAppsComponent4.L0;
                    if (asyncListDiffer4 != null) {
                        asyncListDiffer4.submitList(listEmptyList, new n(recentlyUseAppsComponent4, listEmptyList));
                    }
                    ViewPager2 viewPager27 = recentlyUseAppsComponent4.f11259J;
                    if (viewPager27 != null) {
                        viewPager27.setVisibility(8);
                    }
                    TransmitHandler transmitHandler2 = recentlyUseAppsComponent4.N;
                    if (transmitHandler2 != null) {
                        QmiHandler.removeMessages2(transmitHandler2, 1);
                    }
                    h hVar = recentlyUseAppsComponent4.K;
                    if (hVar != null && (viewPager2 = recentlyUseAppsComponent4.f11259J) != null) {
                        viewPager2.unregisterOnPageChangeCallback(hVar);
                    }
                }
                InterfaceC849650XEq<C829490WZc> interfaceC849650XEq3 = recentlyUseAppsComponent4.L;
                if (interfaceC849650XEq3 != null) {
                    if (c0xgvLIZLLL != null) {
                        strLIZIZ = c0xgvLIZLLL.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(strLIZIZ)) {
                        if (c0xgvLIZLLL != null) {
                            string = c0xgvLIZLLL.LIZIZ();
                        }
                    } else {
                        string = contextRequireContext.getString(R.string.__res_0x7f113958);
                    }
                    interfaceC849650XEq3.updateSubTitle(string);
                }
                InterfaceC849650XEq<C829490WZc> interfaceC849650XEq4 = recentlyUseAppsComponent4.L;
                if (interfaceC849650XEq4 != null) {
                    if (c0xgvLIZLLL != null && c0xgvLIZLLL.LIZLLL()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    interfaceC849650XEq4.updateDotTip(z4);
                }
            }
            if (!z5 && recentlyUseAppsComponent4.r.a.isEmpty() && !recentlyUseAppsComponent4.LJJJJLL() && size > 0) {
                View viewLJJJJLI = recentlyUseAppsComponent4.LJJJJLI();
                if ((viewLJJJJLI instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJJJJLI) != null) {
                    if (HomeSideBarServiceProxy.INSTANCE.useNewStyle()) {
                        int i9 = recentlyUseAppsComponent4.B;
                        int i10 = size / i9;
                        if (size % i9 > 0) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                        int i11 = i10 + i4;
                        C830220Wan c830220Wan4 = recentlyUseAppsComponent4.Q;
                        if (c830220Wan4 != null && (listLJFF2 = c830220Wan4.LJFF()) != null && listLJFF2.size() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int i12 = (i11 * 90) + 60;
                        if (z2) {
                            i5 = 75;
                        } else {
                            i5 = 0;
                        }
                        i3 = i12 + i5;
                    } else {
                        C830220Wan c830220Wan5 = recentlyUseAppsComponent4.Q;
                        if (c830220Wan5 != null && (listLJFF = c830220Wan5.LJFF()) != null && listLJFF.size() > 0) {
                            i = 52;
                        } else {
                            i = 0;
                        }
                        if (size > recentlyUseAppsComponent4.B) {
                            i2 = 162;
                        } else {
                            i2 = 79;
                        }
                        i3 = i + 52 + i2;
                    }
                    recentlyUseAppsComponent4.LJJJJZI(i3, viewGroup, new ALambdaS851S0100000_20(recentlyUseAppsComponent4, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
                }
            } else {
                recentlyUseAppsComponent4.LJJJLIIL(null, Boolean.TRUE);
                C849800XFf c849800XFf2 = recentlyUseAppsComponent4.f;
                if (c849800XFf2 != null) {
                    c849800XFf2.LIZ(true);
                }
            }
        }
        RecentlyUseAppsComponent recentlyUseAppsComponent5 = (RecentlyUseAppsComponent) aConsumerS32S0110000_20.l0;
        recentlyUseAppsComponent5.LJJLIIJ(recentlyUseAppsComponent5.r.getItemCount(), aConsumerS32S0110000_20.z1);
    }

    public AConsumerS32S0110000_20(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
