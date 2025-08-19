package com.bytedance.android.gamecp.business.comment.edit.upload;

import X.C0L7L;
import X.C0WS6;
import X.C19617111iI;
import Y.AConsumerS107S0100000_20;
import Y.AFunctionS453S0100000_20;
import android.content.Context;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.comment.edit.upload.CommentImgUploadCenter;
import com.bytedance.android.gamecp.common.utils.NetworkUtils;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploaderListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS41S0310000_20;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class CommentImgUploadCenter {
    public static final long LJ = C0WS6.LIZ.getValue().LIZIZ();
    public static final String LJFF = "CommentUpload";
    public final LinkedHashMap<String, C0L7L> LIZ = new LinkedHashMap<>();
    public final LinkedHashMap<String, C0L7L> LIZIZ = new LinkedHashMap<>();
    public final CompositeDisposable LIZJ = new CompositeDisposable();
    public final HashMap<List<String>, Function1<LinkedHashMap<String, String>, Unit>> LIZLLL = new HashMap<>();

    public final synchronized void LIZJ(C0L7L c0l7l) {
        if (c0l7l == null) {
            return;
        }
        C0L7L c0l7lRemove = this.LIZ.remove(c0l7l.LIZ);
        if (c0l7lRemove != null) {
            this.LIZIZ.put(c0l7lRemove.LIZ, c0l7lRemove);
        }
    }

    public final synchronized void LIZIZ(List<C0L7L> list, Function1<? super LinkedHashMap<String, String>, Unit> function1, boolean z) {
        String str;
        GameCPLogger.LIZJ(LJFF, "uploadImageComplete");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C0L7L c0l7l : list) {
            C0L7L c0l7l2 = this.LIZIZ.get(c0l7l.LIZ);
            if (c0l7l2 != null && (str = c0l7l2.LIZJ) != null && !StringsKt__StringsKt.isBlank(str)) {
                linkedHashMap.put(c0l7l.LIZ, str);
            }
        }
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS41S0310000_20(this, (CommentImgUploadCenter) z, (boolean) function1, (Function1<? super LinkedHashMap<String, String>, Unit>) linkedHashMap, (LinkedHashMap<String, String>) 1));
    }

    public final void LIZ(final Context ctx, List imgLocalPathLists, final boolean z, final Function1 uploadSuc) {
        Intrinsics.checkNotNullParameter(imgLocalPathLists, "imgLocalPathLists");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(uploadSuc, "uploadSuc");
        if (((ArrayList) imgLocalPathLists).isEmpty()) {
            LIZIZ(CollectionsKt__CollectionsKt.emptyList(), uploadSuc, z);
            return;
        }
        System.currentTimeMillis();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.LIZJ.add(Observable.just(imgLocalPathLists).map(new AFunctionS453S0100000_20(new ALambdaS896S0100000_12(ctx, 25), 0)).map(new AFunctionS453S0100000_20(new Function1<ArrayList<C0L7L>, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.edit.upload.CommentImgUploadCenter$uploadImage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r5v2, types: [X.0WQh] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ArrayList<C0L7L> arrayList) {
                final ArrayList<C0L7L> uploadList = arrayList;
                Intrinsics.checkNotNullParameter(uploadList, "uploadList");
                CommentImgUploadCenter commentImgUploadCenter = this.this$0;
                final ArrayList arrayList2 = new ArrayList();
                Iterator<C0L7L> it = uploadList.iterator();
                while (it.hasNext()) {
                    C0L7L next = it.next();
                    if (!commentImgUploadCenter.LIZIZ.containsKey(next.LIZ)) {
                        arrayList2.add(next);
                    }
                }
                if (arrayList2.isEmpty()) {
                    this.this$0.LIZIZ(uploadList, uploadSuc, z);
                } else {
                    CommentImgUploadCenter commentImgUploadCenter2 = this.this$0;
                    synchronized (commentImgUploadCenter2) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            C0L7L c0l7l = (C0L7L) it2.next();
                            commentImgUploadCenter2.LIZ.put(c0l7l.LIZ, c0l7l);
                        }
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((C0L7L) it3.next()).LIZIZ);
                    }
                    String[] strArr = (String[]) arrayList3.toArray(new String[0]);
                    final CommentImgUploadCenter commentImgUploadCenter3 = this.this$0;
                    CompositeDisposable compositeDisposable = commentImgUploadCenter3.LIZJ;
                    final Ref.BooleanRef booleanRef2 = booleanRef;
                    final Function1<LinkedHashMap<String, String>, Unit> function1 = uploadSuc;
                    final boolean z2 = z;
                    final Context context = ctx;
                    C19617111iI.LIZ(size, strArr, compositeDisposable, new BDImageXUploaderListener() { // from class: X.0WQh
                        @Override // com.ss.bduploader.BDImageXUploaderListener
                        public final void onLog(int i, int i2, String str) {
                        }

                        @Override // com.ss.bduploader.BDImageXUploaderListener
                        public final int imageXUploadCheckNetState(int i, int i2) {
                            return NetworkUtils.LJ(context) ? 1 : 0;
                        }

                        @Override // com.ss.bduploader.BDImageXUploaderListener
                        public final void onNotify(int i, long j, BDImageXInfo bDImageXInfo) {
                            if (i != 0) {
                                String str = null;
                                int i2 = -1;
                                if (i != 6) {
                                    if (i == 7) {
                                        booleanRef2.element = true;
                                        if (bDImageXInfo != null) {
                                            i2 = bDImageXInfo.mFileIndex;
                                        }
                                        CommentImgUploadCenter commentImgUploadCenter4 = commentImgUploadCenter3;
                                        C0L7L c0l7l2 = (C0L7L) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i2);
                                        synchronized (commentImgUploadCenter4) {
                                            String str2 = CommentImgUploadCenter.LJFF;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("uploadImageFail ");
                                            if (c0l7l2 != null) {
                                                str = c0l7l2.LIZ;
                                            }
                                            sb.append(str);
                                            GameCPLogger.LIZJ(str2, StringBuilderCache.release(sb));
                                            if (c0l7l2 == null) {
                                                return;
                                            }
                                            commentImgUploadCenter4.LIZ.remove(c0l7l2.LIZ);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                if (bDImageXInfo != null) {
                                    i2 = bDImageXInfo.mFileIndex;
                                }
                                C0L7L c0l7l3 = (C0L7L) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i2);
                                if (c0l7l3 != null) {
                                    if (bDImageXInfo != null) {
                                        str = bDImageXInfo.mImageTosKey;
                                    }
                                    c0l7l3.LIZJ = str;
                                }
                                commentImgUploadCenter3.LIZJ(c0l7l3);
                                return;
                            }
                            CommentImgUploadCenter commentImgUploadCenter5 = commentImgUploadCenter3;
                            ArrayList<C0L7L> arrayList4 = uploadList;
                            Intrinsics.checkNotNull(arrayList4);
                            commentImgUploadCenter5.LIZIZ(arrayList4, function1, z2);
                        }
                    }, new ALambdaS41S0310000_20(commentImgUploadCenter3, (CommentImgUploadCenter) uploadList, (ArrayList<C0L7L>) function1, (Function1<? super LinkedHashMap<String, String>, Unit>) z2, false));
                }
                return Unit.INSTANCE;
            }
        }, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(4), 2), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(5), 2)));
    }
}
