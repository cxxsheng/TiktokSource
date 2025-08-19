package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.AbsBookProviderProxy;
import com.dragon.reader.lib.datalevel.model.ChapterItem;
import com.dragon.reader.lib.interfaces.IBookProvider;
import com.ss.android.ugc.aweme.bullet.reader.SearchBookProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS406S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1BjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217151BjK extends AbsBookProviderProxy {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2217151BjK(String bookId) {
        super(bookId);
        Intrinsics.checkNotNullParameter(bookId, "bookId");
    }

    @Override // com.dragon.reader.lib.datalevel.AbsBookProviderProxy
    public final IBookProvider initBookProvider(ReaderClient readerClient) {
        Intrinsics.checkNotNullParameter(readerClient, "readerClient");
        return new SearchBookProvider(readerClient);
    }

    public final void LJII(C2217191BjO novelContentData) {
        Integer numLJI;
        Intrinsics.checkNotNullParameter(novelContentData, "novelContentData");
        IBookProvider bookProvider = getBookProvider();
        if (bookProvider != null) {
            SearchBookProvider searchBookProvider = (SearchBookProvider) bookProvider;
            searchBookProvider.h = novelContentData;
            C2217211BjQ c2217211BjQLIZJ = novelContentData.LIZJ();
            String strLJIIJJI = null;
            if (c2217211BjQLIZJ != null) {
                numLJI = c2217211BjQLIZJ.LJI();
            } else {
                numLJI = null;
            }
            String strValueOf = String.valueOf(numLJI);
            C2217211BjQ c2217211BjQLIZJ2 = novelContentData.LIZJ();
            if (c2217211BjQLIZJ2 != null) {
                strLJIIJJI = c2217211BjQLIZJ2.LJIIJJI();
            }
            String strLIZ = C01SS.LIZ(strValueOf, strLJIIJJI);
            if (!searchBookProvider.k.containsKey(strLIZ)) {
                searchBookProvider.k.put(strLIZ, novelContentData);
            }
            searchBookProvider.LJ();
        }
    }

    public final void LJFF(C2217191BjO catalogData) {
        List<C2217181BjN> arrayList;
        List<C2217181BjN> listLJ;
        Intrinsics.checkNotNullParameter(catalogData, "catalogData");
        IBookProvider bookProvider = getBookProvider();
        if (bookProvider != null) {
            SearchBookProvider searchBookProvider = (SearchBookProvider) bookProvider;
            searchBookProvider.e = catalogData;
            C2217211BjQ c2217211BjQLIZJ = catalogData.LIZJ();
            if (c2217211BjQLIZJ == null || (listLJ = c2217211BjQLIZJ.LJ()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJ)) == null) {
                arrayList = new ArrayList<>();
            }
            searchBookProvider.f = arrayList;
            if (Intrinsics.areEqual(C2217291BjY.LIZ(catalogData), "first_selector")) {
                searchBookProvider.LJ();
            } else {
                if (!Intrinsics.areEqual(C2217291BjY.LIZ(catalogData), "first_all")) {
                    return;
                }
                C601602Gd.LIZLLL(searchBookProvider.f, AFLambdaS406S0000000_47.get$arr$(10));
            }
        }
    }

    public final void LJI(C2217191BjO novelContentData) {
        Integer numLJI;
        Integer numLJI2;
        C2217181BjN c2217181BjNPrevious;
        Integer numLJI3;
        String strLJIIJJI;
        String strLJIIJJI2;
        Integer numLJI4;
        Integer numLJI5;
        String strLJIIJJI3;
        Integer numLJI6;
        String strLJIIJJI4;
        Integer numLJI7;
        String strLJIIJJI5;
        String strLJIIL;
        String strLJIIL2;
        String strLJIIJJI6;
        Integer numLJI8;
        String strLIZIZ;
        Integer numLJI9;
        String strLJIIJJI7;
        Integer numLJI10;
        C2217201BjP c2217201BjPLIZLLL;
        String strLIZIZ2;
        C2217201BjP c2217201BjPLIZLLL2;
        String strLJII;
        String strLJII2;
        C2217211BjQ c2217211BjQLIZJ;
        String strLJII3;
        String strLJII4;
        C2217211BjQ c2217211BjQLIZJ2;
        Pair<String, String> pairLIZIZ;
        String first;
        Intrinsics.checkNotNullParameter(novelContentData, "novelContentData");
        IBookProvider bookProvider = getBookProvider();
        if (bookProvider != null) {
            SearchBookProvider searchBookProvider = (SearchBookProvider) bookProvider;
            C2217211BjQ c2217211BjQLIZJ3 = novelContentData.LIZJ();
            String strLJIIJJI8 = null;
            if (c2217211BjQLIZJ3 != null) {
                numLJI = c2217211BjQLIZJ3.LJI();
            } else {
                numLJI = null;
            }
            C2217211BjQ c2217211BjQLIZJ4 = searchBookProvider.h.LIZJ();
            if (c2217211BjQLIZJ4 != null) {
                numLJI2 = c2217211BjQLIZJ4.LJI();
            } else {
                numLJI2 = null;
            }
            String str = "";
            if (Intrinsics.areEqual(numLJI, numLJI2)) {
                C2217211BjQ c2217211BjQLIZJ5 = novelContentData.LIZJ();
                if (c2217211BjQLIZJ5 != null) {
                    strLJIIL = c2217211BjQLIZJ5.LJIIL();
                } else {
                    strLJIIL = null;
                }
                C2217211BjQ c2217211BjQLIZJ6 = searchBookProvider.h.LIZJ();
                if (c2217211BjQLIZJ6 != null) {
                    strLJIIL2 = c2217211BjQLIZJ6.LJIIL();
                } else {
                    strLJIIL2 = null;
                }
                if (!Intrinsics.areEqual(strLJIIL, strLJIIL2)) {
                    Set<Map.Entry<String, ChapterItem>> setEntrySet = searchBookProvider.c.getBookProviderProxy().getBook().getChapterLinkedHashMap().entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    Object obj = null;
                    for (Object obj2 : setEntrySet) {
                        Object value = ((Map.Entry) obj2).getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        ChapterItem chapterItem = (ChapterItem) value;
                        Intrinsics.checkNotNullParameter(chapterItem, "chapterItem");
                        if (chapterItem.getChapterId().length() != 0 && chapterItem.getChapterName().length() != 0 && (pairLIZIZ = C01SS.LIZIZ(chapterItem.getChapterId())) != null && (first = pairLIZIZ.getFirst()) != null && SearchBookProvider.LIZLLL(first, chapterItem.getChapterName(), novelContentData)) {
                            obj = obj2;
                        }
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    LinkedHashMap<String, ChapterItem> linkedHashMap = new LinkedHashMap<>();
                    if (entry != null) {
                        for (Map.Entry<String, ChapterItem> entry2 : searchBookProvider.c.getBookProviderProxy().getBook().getChapterLinkedHashMap().entrySet()) {
                            Intrinsics.checkNotNullExpressionValue(entry2, "next(...)");
                            Map.Entry<String, ChapterItem> entry3 = entry2;
                            linkedHashMap.put(entry3.getKey(), entry3.getValue());
                            if (Intrinsics.areEqual(entry3.getKey(), entry.getKey())) {
                                String key = entry3.getKey();
                                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                                if (StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) "_next_page", false, 2, (Object) null)) {
                                    if (searchBookProvider.k.containsKey(entry3.getKey())) {
                                        C2217191BjO c2217191BjO = (C2217191BjO) ((LinkedHashMap) searchBookProvider.k).get(entry3.getKey());
                                        if (c2217191BjO != null && (c2217211BjQLIZJ2 = c2217191BjO.LIZJ()) != null) {
                                            strLJII3 = c2217211BjQLIZJ2.LJII();
                                        } else {
                                            strLJII3 = null;
                                        }
                                        C2217211BjQ c2217211BjQLIZJ7 = novelContentData.LIZJ();
                                        if (c2217211BjQLIZJ7 != null) {
                                            strLJII4 = c2217211BjQLIZJ7.LJII();
                                        } else {
                                            strLJII4 = null;
                                        }
                                        if (!Intrinsics.areEqual(strLJII3, strLJII4)) {
                                            searchBookProvider.LIZ(linkedHashMap, entry3, novelContentData);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("notifyBookChanged success1:  ");
                                            sb.append(entry3.getKey());
                                            StringBuilderCache.release(sb);
                                        }
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("notifyBookChanged error:  same content ");
                                    C2217191BjO c2217191BjO2 = (C2217191BjO) ((LinkedHashMap) searchBookProvider.k).get(entry3.getKey());
                                    if (c2217191BjO2 != null && (c2217211BjQLIZJ = c2217191BjO2.LIZJ()) != null) {
                                        strLJII = c2217211BjQLIZJ.LJII();
                                    } else {
                                        strLJII = null;
                                    }
                                    C2217211BjQ c2217211BjQLIZJ8 = novelContentData.LIZJ();
                                    if (c2217211BjQLIZJ8 != null) {
                                        strLJII2 = c2217211BjQLIZJ8.LJII();
                                    } else {
                                        strLJII2 = null;
                                    }
                                    sb2.append(!Intrinsics.areEqual(strLJII, strLJII2));
                                    StringBuilderCache.release(sb2);
                                } else {
                                    searchBookProvider.LIZ(linkedHashMap, entry3, novelContentData);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("notifyBookChanged success2:  ");
                                    sb3.append(entry3.getKey());
                                    StringBuilderCache.release(sb3);
                                }
                            }
                        }
                    } else {
                        C601602Gd.LIZLLL(searchBookProvider.f, AFLambdaS406S0000000_47.get$arr$(9));
                        List<C2217181BjN> list = searchBookProvider.f;
                        C2217211BjQ c2217211BjQLIZJ9 = novelContentData.LIZJ();
                        if (c2217211BjQLIZJ9 != null) {
                            strLJIIJJI6 = c2217211BjQLIZJ9.LJIIJJI();
                        } else {
                            strLJIIJJI6 = null;
                        }
                        C2217211BjQ c2217211BjQLIZJ10 = novelContentData.LIZJ();
                        if (c2217211BjQLIZJ10 != null) {
                            numLJI8 = c2217211BjQLIZJ10.LJI();
                        } else {
                            numLJI8 = null;
                        }
                        C2217181BjN c2217181BjN = new C2217181BjN(strLJIIJJI6, numLJI8, novelContentData.LIZLLL());
                        c2217181BjN.LIZLLL = true;
                        list.add(c2217181BjN);
                        C2217211BjQ c2217211BjQLIZJ11 = novelContentData.LIZJ();
                        if (c2217211BjQLIZJ11 != null && (c2217201BjPLIZLLL2 = c2217211BjQLIZJ11.LIZLLL()) != null) {
                            strLIZIZ = c2217201BjPLIZLLL2.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        if (C601602Gd.LIZJ(strLIZIZ)) {
                            List<C2217181BjN> list2 = searchBookProvider.f;
                            C2217211BjQ c2217211BjQLIZJ12 = novelContentData.LIZJ();
                            if (c2217211BjQLIZJ12 != null && (c2217201BjPLIZLLL = c2217211BjQLIZJ12.LIZLLL()) != null && (strLIZIZ2 = c2217201BjPLIZLLL.LIZIZ()) != null) {
                                str = strLIZIZ2;
                            }
                            C2217181BjN c2217181BjN2 = new C2217181BjN("fakePage", 0, str);
                            c2217181BjN2.LIZLLL = true;
                            list2.add(c2217181BjN2);
                        }
                        linkedHashMap = searchBookProvider.LIZIZ();
                        Map<String, C2217191BjO> map = searchBookProvider.k;
                        StringBuilder sb4 = StringBuilderCache.get();
                        C2217211BjQ c2217211BjQLIZJ13 = novelContentData.LIZJ();
                        if (c2217211BjQLIZJ13 != null) {
                            numLJI9 = c2217211BjQLIZJ13.LJI();
                        } else {
                            numLJI9 = null;
                        }
                        sb4.append(numLJI9);
                        C2217211BjQ c2217211BjQLIZJ14 = novelContentData.LIZJ();
                        if (c2217211BjQLIZJ14 != null) {
                            strLJIIJJI7 = c2217211BjQLIZJ14.LJIIJJI();
                        } else {
                            strLJIIJJI7 = null;
                        }
                        sb4.append(strLJIIJJI7);
                        if (!map.containsKey(StringBuilderCache.release(sb4))) {
                            Map<String, C2217191BjO> map2 = searchBookProvider.k;
                            C2217211BjQ c2217211BjQLIZJ15 = novelContentData.LIZJ();
                            if (c2217211BjQLIZJ15 != null) {
                                numLJI10 = c2217211BjQLIZJ15.LJI();
                            } else {
                                numLJI10 = null;
                            }
                            String strValueOf = String.valueOf(numLJI10);
                            C2217211BjQ c2217211BjQLIZJ16 = novelContentData.LIZJ();
                            if (c2217211BjQLIZJ16 != null) {
                                strLJIIJJI8 = c2217211BjQLIZJ16.LJIIJJI();
                            }
                            map2.put(C01SS.LIZ(strValueOf, strLJIIJJI8), novelContentData);
                        }
                    }
                    searchBookProvider.c.getBookProviderProxy().getBook().setChapterLinkedHashMap(linkedHashMap);
                    searchBookProvider.c.getCatalogProvider().notifyBookChanged();
                    return;
                }
            }
            List<C2217181BjN> list3 = searchBookProvider.f;
            ListIterator<C2217181BjN> listIterator = list3.listIterator(list3.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    c2217181BjNPrevious = listIterator.previous();
                    C2217181BjN c2217181BjN3 = c2217181BjNPrevious;
                    if (SearchBookProvider.LIZLLL(String.valueOf(c2217181BjN3.LIZIZ()), c2217181BjN3.LIZ(), novelContentData)) {
                        break;
                    }
                } else {
                    c2217181BjNPrevious = null;
                    break;
                }
            }
            Map<String, C2217191BjO> map3 = searchBookProvider.k;
            StringBuilder sb5 = StringBuilderCache.get();
            C2217211BjQ c2217211BjQLIZJ17 = novelContentData.LIZJ();
            if (c2217211BjQLIZJ17 != null) {
                numLJI3 = c2217211BjQLIZJ17.LJI();
            } else {
                numLJI3 = null;
            }
            sb5.append(numLJI3);
            C2217211BjQ c2217211BjQLIZJ18 = novelContentData.LIZJ();
            if (c2217211BjQLIZJ18 != null) {
                strLJIIJJI = c2217211BjQLIZJ18.LJIIJJI();
            } else {
                strLJIIJJI = null;
            }
            sb5.append(strLJIIJJI);
            if (!map3.containsKey(StringBuilderCache.release(sb5))) {
                Map<String, C2217191BjO> map4 = searchBookProvider.k;
                C2217211BjQ c2217211BjQLIZJ19 = novelContentData.LIZJ();
                if (c2217211BjQLIZJ19 != null) {
                    numLJI7 = c2217211BjQLIZJ19.LJI();
                } else {
                    numLJI7 = null;
                }
                String strValueOf2 = String.valueOf(numLJI7);
                C2217211BjQ c2217211BjQLIZJ20 = novelContentData.LIZJ();
                if (c2217211BjQLIZJ20 != null) {
                    strLJIIJJI5 = c2217211BjQLIZJ20.LJIIJJI();
                } else {
                    strLJIIJJI5 = null;
                }
                map4.put(C01SS.LIZ(strValueOf2, strLJIIJJI5), novelContentData);
            }
            if (c2217181BjNPrevious == null) {
                List<C2217181BjN> list4 = searchBookProvider.f;
                C2217211BjQ c2217211BjQLIZJ21 = novelContentData.LIZJ();
                if (c2217211BjQLIZJ21 != null) {
                    strLJIIJJI2 = c2217211BjQLIZJ21.LJIIJJI();
                } else {
                    strLJIIJJI2 = null;
                }
                C2217211BjQ c2217211BjQLIZJ22 = novelContentData.LIZJ();
                if (c2217211BjQLIZJ22 != null) {
                    numLJI4 = c2217211BjQLIZJ22.LJI();
                } else {
                    numLJI4 = null;
                }
                C2217181BjN c2217181BjN4 = new C2217181BjN(strLJIIJJI2, numLJI4, novelContentData.LIZLLL());
                c2217181BjN4.LIZLLL = true;
                list4.add(c2217181BjN4);
                LinkedHashMap<String, ChapterItem> chapterLinkedHashMap = searchBookProvider.c.getBookProviderProxy().getBook().getChapterLinkedHashMap();
                C2217211BjQ c2217211BjQLIZJ23 = novelContentData.LIZJ();
                if (c2217211BjQLIZJ23 != null) {
                    numLJI5 = c2217211BjQLIZJ23.LJI();
                } else {
                    numLJI5 = null;
                }
                String strValueOf3 = String.valueOf(numLJI5);
                C2217211BjQ c2217211BjQLIZJ24 = novelContentData.LIZJ();
                if (c2217211BjQLIZJ24 != null) {
                    strLJIIJJI3 = c2217211BjQLIZJ24.LJIIJJI();
                } else {
                    strLJIIJJI3 = null;
                }
                String strLIZ = C01SS.LIZ(strValueOf3, strLJIIJJI3);
                C2217211BjQ c2217211BjQLIZJ25 = novelContentData.LIZJ();
                if (c2217211BjQLIZJ25 != null) {
                    numLJI6 = c2217211BjQLIZJ25.LJI();
                } else {
                    numLJI6 = null;
                }
                String strValueOf4 = String.valueOf(numLJI6);
                C2217211BjQ c2217211BjQLIZJ26 = novelContentData.LIZJ();
                if (c2217211BjQLIZJ26 != null) {
                    strLJIIJJI8 = c2217211BjQLIZJ26.LJIIJJI();
                }
                String strLIZ2 = C01SS.LIZ(strValueOf4, strLJIIJJI8);
                C2217211BjQ c2217211BjQLIZJ27 = novelContentData.LIZJ();
                if (c2217211BjQLIZJ27 != null && (strLJIIJJI4 = c2217211BjQLIZJ27.LJIIJJI()) != null) {
                    str = strLJIIJJI4;
                }
                chapterLinkedHashMap.put(strLIZ, new ChapterItem(strLIZ2, str));
                searchBookProvider.c.getBookProviderProxy().getBook().setChapterLinkedHashMap(chapterLinkedHashMap);
                searchBookProvider.c.getCatalogProvider().notifyBookChanged();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("notifyBookChanged success5:  ");
                sb6.append(chapterLinkedHashMap.keySet());
                StringBuilderCache.release(sb6);
            }
        }
    }
}
