package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.Face;
import com.bytedance.ilasdk.jni.FaceCluster;
import com.bytedance.ilasdk.jni.FaceClusterVector;
import com.bytedance.ilasdk.jni.FaceVector;
import com.bytedance.ilasdk.jni.IntVector;
import com.bytedance.ilasdk.jni.LocationCluster;
import com.bytedance.ilasdk.jni.LocationClusterVector;
import com.bytedance.ilasdk.jni.Search;
import com.bytedance.ilasdk.jni.SearchQuery;
import com.bytedance.ilasdk.jni.SearchResult;
import com.bytedance.ilasdk.jni.SearchResultEx;
import com.bytedance.ilasdk.jni.SearchTagQueryVector;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.ilasdk.jni.Tag;
import com.bytedance.ilasdk.jni.TagAssetInfo;
import com.bytedance.ilasdk.jni.TagAssetInfoVector;
import com.bytedance.ilasdk.jni.TagType;
import com.bytedance.ilasdk.jni.TagVector;
import com.bytedance.ilasdk.jni.TimeCluster;
import com.bytedance.ilasdk.jni.TimeClusterVector;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.als.search.repository.api.TagTypeSearchInfo;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QUK, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QUK {
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0yb7] */
    public static C1868010ybM LIZ() {
        final AFLambdaS314S0000000_16 aFLambdaS314S0000000_16 = AFLambdaS314S0000000_16.get$arr$(66);
        final AFLambdaS314S0000000_16 aFLambdaS314S0000000_162 = AFLambdaS314S0000000_16.get$arr$(67);
        final AFLambdaS307S0000000_11 aFLambdaS307S0000000_11 = AFLambdaS307S0000000_11.get$arr$(383);
        final AFLambdaS314S0000000_16 aFLambdaS314S0000000_163 = AFLambdaS314S0000000_16.get$arr$(68);
        return new C1868010ybM(new InterfaceC1868020ybN<C0QUU>(aFLambdaS314S0000000_16, aFLambdaS314S0000000_162, aFLambdaS307S0000000_11, aFLambdaS314S0000000_163) { // from class: X.0yb7
            public final Function0<Integer> LIZ;
            public final Function0<Integer> LIZIZ;
            public final Function0<C0IR8> LIZJ;
            public final Function0<TagTypeSearchInfo> LIZLLL;
            public final Map<String, Bitmap> LJ;

            @Override // X.InterfaceC1868020ybN
            public final void destroy() {
                Iterator it = ((LinkedHashMap) this.LJ).entrySet().iterator();
                while (it.hasNext()) {
                    Bitmap bitmap = (Bitmap) ((Map.Entry) it.next()).getValue();
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                ((LinkedHashMap) this.LJ).clear();
            }

            @Override // X.InterfaceC1868020ybN
            public final List<C0QUU> LJFF() {
                ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
                iLASDKImpl.getClass();
                TimeClusterVector timeClusterVectorLJIIL = iLASDKImpl.LJIIL(this.LIZ.invoke().intValue(), CollectionsKt__CollectionsKt.emptyList());
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(timeClusterVectorLJIIL, 10));
                Iterator<TimeCluster> it = timeClusterVectorLJIIL.iterator();
                while (it.hasNext()) {
                    TimeCluster next = it.next();
                    StringVector asset_ids_ = next.getAsset_ids_();
                    Intrinsics.checkNotNullExpressionValue(asset_ids_, "getAsset_ids_(...)");
                    String name_ = next.getName_();
                    Intrinsics.checkNotNullExpressionValue(name_, "getName_(...)");
                    String asset_id_ = next.getCover_asset_().getAsset_id_();
                    Intrinsics.checkNotNullExpressionValue(asset_id_, "getAsset_id_(...)");
                    arrayList.add(new C0QUT(asset_ids_, name_, asset_id_));
                }
                return arrayList;
            }

            @Override // X.InterfaceC1868020ybN
            public final List<C0QUU> LIZLLL() {
                TagType tagType;
                C1776050wD2.LIZ.getClass();
                switch (C1868070ybS.LIZ[this.LIZLLL.invoke().ordinal()]) {
                    case 1:
                        tagType = TagType.kTagTypeAll;
                        break;
                    case 2:
                        tagType = TagType.kTagTypeC1;
                        break;
                    case 3:
                        tagType = TagType.kTagTypeRelation;
                        break;
                    case 4:
                        tagType = TagType.kTagTypeC300;
                        break;
                    case 5:
                        tagType = TagType.kTagTypeC3;
                        break;
                    case 6:
                        tagType = TagType.kTagTypeVideoCls;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                int iIntValue = this.LIZ.invoke().intValue();
                Intrinsics.checkNotNullParameter(tagType, "tagType");
                Search search = ILASDKImpl.LJIIIZ;
                if (search != null) {
                    TagVector tagVectorSearchTagCluster = search.SearchTagCluster(tagType.swigValue(), iIntValue);
                    Intrinsics.checkNotNullExpressionValue(tagVectorSearchTagCluster, "checkNotNull(search).Sea….swigValue(), filterSize)");
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tagVectorSearchTagCluster, 10));
                    Iterator<Tag> it = tagVectorSearchTagCluster.iterator();
                    while (it.hasNext()) {
                        Tag next = it.next();
                        TagAssetInfoVector asset_ids_ = next.getAsset_ids_();
                        Intrinsics.checkNotNullExpressionValue(asset_ids_, "getAsset_ids_(...)");
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asset_ids_, 10));
                        Iterator<TagAssetInfo> it2 = asset_ids_.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(it2.next().getAsset_id_());
                        }
                        String tag_name_ = next.getTag_name_();
                        Intrinsics.checkNotNullExpressionValue(tag_name_, "getTag_name_(...)");
                        String asset_id_ = next.getCover_asset_().getAsset_id_();
                        Intrinsics.checkNotNullExpressionValue(asset_id_, "getAsset_id_(...)");
                        arrayList.add(new C0QUT(arrayList2, tag_name_, asset_id_));
                    }
                    return arrayList;
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }

            @Override // X.InterfaceC1868020ybN
            public final List<C0QUU> LJ() {
                ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
                iLASDKImpl.getClass();
                FaceClusterVector faceClusterVectorLJIIJJI = iLASDKImpl.LJIIJJI(new IntVector(), this.LIZIZ.invoke().intValue());
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(faceClusterVectorLJIIJJI, 10));
                Iterator<FaceCluster> it = faceClusterVectorLJIIJJI.iterator();
                while (it.hasNext()) {
                    FaceCluster next = it.next();
                    FaceVector asset_infos_ = next.getAsset_infos_();
                    Intrinsics.checkNotNullExpressionValue(asset_infos_, "getAsset_infos_(...)");
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asset_infos_, 10));
                    Iterator<Face> it2 = asset_infos_.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(it2.next().getAsset_id_());
                    }
                    FaceVector asset_infos_2 = next.getAsset_infos_();
                    Intrinsics.checkNotNullExpressionValue(asset_infos_2, "getAsset_infos_(...)");
                    String strValueOf = String.valueOf(next.getId_());
                    Face cover_face_ = next.getCover_face_();
                    Intrinsics.checkNotNullExpressionValue(cover_face_, "getCover_face_(...)");
                    arrayList.add(new C0QUS(arrayList2, asset_infos_2, strValueOf, cover_face_));
                }
                return arrayList;
            }

            @Override // X.InterfaceC1868020ybN
            public final List<C0QUU> LJII() {
                C0IR8 c0ir8Invoke = this.LIZJ.invoke();
                C1776050wD2.LIZ.getClass();
                List<String> locationCountryNames = c0ir8Invoke.LIZ;
                List<String> locationCityNames = c0ir8Invoke.LIZIZ;
                int iIntValue = this.LIZ.invoke().intValue();
                Intrinsics.checkNotNullParameter(locationCountryNames, "locationCountryNames");
                Intrinsics.checkNotNullParameter(locationCityNames, "locationCityNames");
                Search search = ILASDKImpl.LJIIIZ;
                if (search != null) {
                    LocationClusterVector locationClusterVectorSearchLocationCluster = search.SearchLocationCluster(new StringVector(locationCountryNames), new StringVector(locationCityNames), iIntValue);
                    Intrinsics.checkNotNullExpressionValue(locationClusterVectorSearchLocationCluster, "checkNotNull(search).Sea…onCityNames), filterSize)");
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(locationClusterVectorSearchLocationCluster, 10));
                    Iterator<LocationCluster> it = locationClusterVectorSearchLocationCluster.iterator();
                    while (it.hasNext()) {
                        LocationCluster next = it.next();
                        StringVector asset_ids_ = next.getAsset_ids_();
                        Intrinsics.checkNotNullExpressionValue(asset_ids_, "getAsset_ids_(...)");
                        String name_ = next.getName_();
                        Intrinsics.checkNotNullExpressionValue(name_, "getName_(...)");
                        String asset_id_ = next.getCover_asset_().getAsset_id_();
                        Intrinsics.checkNotNullExpressionValue(asset_id_, "getAsset_id_(...)");
                        arrayList.add(new C0QUT(asset_ids_, name_, asset_id_));
                    }
                    return arrayList;
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }

            @Override // X.InterfaceC1868020ybN
            public final SearchResultEx LIZJ(SearchQuery searchQuery) {
                Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
                ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
                iLASDKImpl.getClass();
                return iLASDKImpl.LJIILIIL(searchQuery);
            }

            @Override // X.InterfaceC1868020ybN
            public final SearchTagQueryVector LIZ(String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                InterfaceC1148510fss.LIZ.getClass();
                C1776050wD2.LIZ.getClass();
                if (!ILASDKImpl.LJIILJJIL(null)) {
                    return null;
                }
                return Search.ParseJson(jsonString);
            }

            @Override // X.InterfaceC1868020ybN
            public final List<C0QUU> LJI(SearchQuery searchQuery) {
                Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
                try {
                    ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
                    iLASDKImpl.getClass();
                    AssetVector asset_list_ = iLASDKImpl.LJIILIIL(searchQuery).getAsset_list_();
                    Intrinsics.checkNotNullExpressionValue(asset_list_, "getAsset_list_(...)");
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asset_list_, 10));
                    Iterator<Asset> it = asset_list_.iterator();
                    while (it.hasNext()) {
                        Asset next = it.next();
                        Intrinsics.checkNotNull(next);
                        arrayList.add(new C0QUW(next));
                    }
                    return arrayList;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.als.sea.rep.im.DefaultILASearchDataSource", "searchWithQuery", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return CollectionsKt__CollectionsKt.emptyList();
                }
            }

            @Override // X.InterfaceC1868020ybN
            public final List<C0QUU> search(String keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                C1776050wD2.LIZ.getClass();
                Search search = ILASDKImpl.LJIIIZ;
                if (search != null) {
                    SearchResult searchResultSearchText = search.SearchText(keyword, true);
                    Intrinsics.checkNotNullExpressionValue(searchResultSearchText, "checkNotNull(search).SearchText(text, true)");
                    StringVector asset_ids_ = searchResultSearchText.getAsset_ids_();
                    Intrinsics.checkNotNullExpressionValue(asset_ids_, "getAsset_ids_(...)");
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asset_ids_, 10));
                    Iterator<String> it = asset_ids_.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        Intrinsics.checkNotNull(next);
                        arrayList.add(new C0QUV(next, next));
                    }
                    return arrayList;
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }

            /* JADX WARN: Removed duplicated region for block: B:83:0x02a3  */
            @Override // X.InterfaceC1868020ybN
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map LIZIZ(X.C0QUS r21) {
                /*
                    Method dump skipped, instructions count: 816
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1867860yb7.LIZIZ(X.0QUS):java.util.Map");
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS314S0000000_16, "filterSizeProvider");
                Intrinsics.checkNotNullParameter(aFLambdaS314S0000000_162, "faceAssetSizeProvider");
                Intrinsics.checkNotNullParameter(aFLambdaS307S0000000_11, "searchLocationInfoProvider");
                Intrinsics.checkNotNullParameter(aFLambdaS314S0000000_163, "searchTagTypeInfoProvider");
                this.LIZ = aFLambdaS314S0000000_16;
                this.LIZIZ = aFLambdaS314S0000000_162;
                this.LIZJ = aFLambdaS307S0000000_11;
                this.LIZLLL = aFLambdaS314S0000000_163;
                ILASDKInitializer.LIZ.LIZIZ();
                this.LJ = new LinkedHashMap();
            }
        });
    }
}
