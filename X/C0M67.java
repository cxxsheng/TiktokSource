package X;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsNitaView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ExtentionsKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M67, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M67 {
    @JvmStatic
    public static void LIZ(final Activity context, MediaChooseParameters parameters, int i) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intent intent = new Intent(context, (Class<?>) MediaChooseActivity.class);
        intent.putExtra("extra_choose_parameters", parameters);
        intent.putExtra("picure_choose_origin", i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(context, intent, 2001);
        if (ImAlbumRefactorExp.LIZ()) {
            C566920M5f.LIZ("album open start,preloadAlbumView");
            QueryMediaType queryType = ExtentionsKt.LJ(parameters);
            Intrinsics.checkNotNullParameter(queryType, "queryType");
            if (ImAlbumRefactorExp.LIZ() && (iLIZJ = ImMediaDataSetting.LIZIZ().LIZJ()) > 0) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C567170M6e c567170M6e = C0M7T.LIZ.LIZ;
                String str = MediaAlbum2.h;
                MediaAlbum2 menuAlbum2 = C439630H5q.LIZIZ();
                c567170M6e.getClass();
                Intrinsics.checkNotNullParameter(menuAlbum2, "menuAlbum2");
                C567150M6c c567150M6cLIZIZ = c567170M6e.LIZIZ(queryType, menuAlbum2);
                c567150M6cLIZIZ.LIZJ = c567170M6e.LIZ.LJIIIIZZ();
                final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.take(c567150M6cLIZIZ.LJFF(QueryMediaType.All), iLIZJ));
                final ArrayList arrayList = new ArrayList();
                if (ExtentionsKt.LJFF()) {
                    int size = mutableList.size();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : mutableList) {
                        if (((MediaModel) obj).isVideo()) {
                            arrayList2.add(obj);
                        }
                    }
                    final int size2 = arrayList2.size();
                    final int i2 = size - size2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preloadItemViewHolderView videoCnt ");
                    sb.append(size2);
                    sb.append(" imageCnt ");
                    sb.append(i2);
                    C566920M5f.LIZ(StringBuilderCache.release(sb));
                    AbstractC678220QcD abstractC678220QcD = new AbstractC678220QcD(size2) { // from class: X.0M69
                        public static final /* synthetic */ int b = 0;
                        public final int a;

                        @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                        public final String viewTag() {
                            return "Album_Item_Video_Nita_View";
                        }

                        @Override // com.bytedance.nita.api.INitaView
                        public final int[] layoutResIds() {
                            ArrayList arrayList3 = new ArrayList();
                            int i3 = this.a;
                            if (i3 >= 0) {
                                int i4 = 0;
                                while (true) {
                                    arrayList3.add(Integer.valueOf(R.layout.__res_0x7f0d1930));
                                    if (i4 == i3) {
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            return CollectionsKt___CollectionsKt.toIntArray(arrayList3);
                        }

                        {
                            this.a = size2;
                        }
                    };
                    Nita nita = Nita.INSTANCE;
                    nita.addNitaView(abstractC678220QcD);
                    arrayList.add(abstractC678220QcD);
                    AbstractC678220QcD abstractC678220QcD2 = new AbstractC678220QcD(i2) { // from class: X.0M68
                        public static final /* synthetic */ int b = 0;
                        public final int a;

                        @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                        public final String viewTag() {
                            return "Album_Item_Image_Nita_View";
                        }

                        @Override // com.bytedance.nita.api.INitaView
                        public final int[] layoutResIds() {
                            ArrayList arrayList3 = new ArrayList();
                            int i3 = this.a;
                            if (i3 >= 0) {
                                int i4 = 0;
                                while (true) {
                                    arrayList3.add(Integer.valueOf(R.layout.__res_0x7f0d192f));
                                    if (i4 == i3) {
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            return CollectionsKt___CollectionsKt.toIntArray(arrayList3);
                        }

                        {
                            this.a = i2;
                        }
                    };
                    nita.addNitaView(abstractC678220QcD2);
                    arrayList.add(abstractC678220QcD2);
                }
                Task.call(new Callable() { // from class: X.0M6F
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        List<AbstractC678220QcD> list = arrayList;
                        Activity activity = context;
                        for (AbsNitaView absNitaView : list) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("preloadAlbumView start ");
                            sb2.append(absNitaView.viewTag());
                            sb2.append(" size ");
                            sb2.append(absNitaView.layoutResIds().length);
                            C566920M5f.LIZ(StringBuilderCache.release(sb2));
                            Nita.INSTANCE.preCreateView(absNitaView.viewTag(), 1, ExtentionsKt.LIZLLL(activity));
                        }
                        List<MediaModel> dataList = mutableList;
                        Intrinsics.checkNotNullParameter(dataList, "dataList");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("preloadToBitmapCache start size ");
                        sb3.append(dataList.size());
                        C566920M5f.LIZ(StringBuilderCache.release(sb3));
                        Iterator<T> it = dataList.iterator();
                        while (it.hasNext()) {
                            ExtentionsKt.LJI((MediaModel) it.next(), "preloadToBitmapCache");
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("preloadAlbumView cost ");
                        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        C566920M5f.LIZ(StringBuilderCache.release(sb4));
                        return Unit.INSTANCE;
                    }
                }, ThreadPoolHelper.getIOExecutor());
                return;
            }
            return;
        }
        C566920M5f.LIZ("album open startLoad");
        C567350M6w.LIZJ((FragmentActivity) context, parameters);
    }
}
