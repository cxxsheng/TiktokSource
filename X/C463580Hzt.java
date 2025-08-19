package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.common.exception.DataInvalidException;
import com.bytedance.user.engagement.hw.search.BdIndexData;
import com.bytedance.user.engagement.hw.search.DonationBatch;
import com.bytedance.user.engagement.hw.search.donate.model.DonationType;
import com.huawei.searchabilitymanager.client.SearchServiceAbility;
import com.huawei.searchabilitymanager.client.model.SearchableItemAttributeSet;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463580Hzt {
    public static final float LIZLLL(BdIndexData bdIndexData) {
        Intrinsics.checkNotNullParameter(bdIndexData, "<this>");
        Float f = bdIndexData.ranking_hint;
        if (f == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    public static final int LJFF(DonationBatch donationBatch) {
        Intrinsics.checkNotNullParameter(donationBatch, "<this>");
        return donationBatch.insert.size() + donationBatch.update.size() + donationBatch.delete.size();
    }

    public static final boolean LJ(DonationBatch donationBatch) {
        Intrinsics.checkNotNullParameter(donationBatch, "<this>");
        Boolean bool = donationBatch.delete_all;
        if ((bool != null && bool.booleanValue()) || !donationBatch.insert.isEmpty() || !donationBatch.update.isEmpty() || !donationBatch.delete.isEmpty()) {
            return false;
        }
        return true;
    }

    public static final List<C463540Hzp> LIZ(DonationBatch donationBatch) {
        Intrinsics.checkNotNullParameter(donationBatch, "<this>");
        return CollectionsKt__CollectionsKt.mutableListOf(new C463540Hzp(DonationType.Insert.getValue(), 0, donationBatch.insert.size()), new C463540Hzp(DonationType.Update.getValue(), 0, donationBatch.update.size()), new C463540Hzp(DonationType.Delete.getValue(), 0, donationBatch.delete.size()));
    }

    public static final void LIZIZ(BdIndexData bdIndexData, DonationType donateType) throws DataInvalidException, ParseException {
        Intrinsics.checkNotNullParameter(bdIndexData, "<this>");
        Intrinsics.checkNotNullParameter(donateType, "donateType");
        int i = C463570Hzs.LIZ[donateType.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                C463590Hzu.LIZ("unique_identifier", bdIndexData.unique_identifier);
                return;
            }
            return;
        }
        C463590Hzu.LIZ("unique_identifier", bdIndexData.unique_identifier);
        C463590Hzu.LIZ("content_type", bdIndexData.content_type);
        C463590Hzu.LIZ("display_name", bdIndexData.display_name);
        C463590Hzu.LIZ(MiPushMessage.KEY_DESC, bdIndexData.description);
        C463590Hzu.LIZ("logo_url", bdIndexData.logo_url);
        C463590Hzu.LIZ("metadata_modification_date", bdIndexData.metadata_modification_date);
        if (LIZLLL(bdIndexData) > 0.0f && LIZLLL(bdIndexData) <= 100.0f) {
            C463590Hzu.LIZ("group_id", bdIndexData.group_id);
            C463590Hzu.LIZ("data_url", bdIndexData.data_url);
            if (TextUtils.isEmpty(bdIndexData.expiration_date)) {
                return;
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy.MM.dd", Locale.getDefault());
            String str = simpleDateFormat.format(new Date());
            Date date = simpleDateFormat.parse(bdIndexData.expiration_date);
            Date date2 = simpleDateFormat.parse(str);
            if (!date2.after(date) && !date2.equals(date)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cur IndexData is expired,currentDate:");
            sb.append((Object) str);
            sb.append(" expiration_date:");
            sb.append((Object) bdIndexData.expiration_date);
            C463590Hzu.LIZJ("expiration_date", StringBuilderCache.release(sb));
            throw null;
        }
        C463590Hzu.LIZJ("ranking_hint", "ranking_hint must in (0,100]");
        throw null;
    }

    public static final SearchableItemAttributeSet LIZJ(BdIndexData bdIndexData, SearchServiceAbility searchServiceAbility) {
        Intrinsics.checkNotNullParameter(bdIndexData, "<this>");
        Intrinsics.checkNotNullParameter(searchServiceAbility, "searchServiceAbility");
        SearchableItemAttributeSet searchableItemAttributeSetInitWithUniqueIdentifier = searchServiceAbility.initWithUniqueIdentifier(bdIndexData.unique_identifier, bdIndexData.group_id);
        if (!TextUtils.isEmpty(bdIndexData.content_type)) {
            searchableItemAttributeSetInitWithUniqueIdentifier.setContentType(bdIndexData.content_type);
        }
        if (!TextUtils.isEmpty(bdIndexData.display_name)) {
            searchableItemAttributeSetInitWithUniqueIdentifier.setDisplayName(bdIndexData.display_name);
        }
        if (!TextUtils.isEmpty(bdIndexData.description)) {
            searchableItemAttributeSetInitWithUniqueIdentifier.setDescription(bdIndexData.description);
        }
        if (!TextUtils.isEmpty(bdIndexData.logo_url)) {
            searchableItemAttributeSetInitWithUniqueIdentifier.setLogoURL(bdIndexData.logo_url);
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy.MM.dd", Locale.getDefault());
        if (!TextUtils.isEmpty(bdIndexData.metadata_modification_date)) {
            searchableItemAttributeSetInitWithUniqueIdentifier.setMetadataModificationDate(simpleDateFormat.parse(bdIndexData.metadata_modification_date));
        }
        if (!TextUtils.isEmpty(bdIndexData.group_id)) {
            searchableItemAttributeSetInitWithUniqueIdentifier.setGroupId(bdIndexData.group_id);
        }
        if (!TextUtils.isEmpty(bdIndexData.data_url)) {
            searchableItemAttributeSetInitWithUniqueIdentifier.setDataURI(bdIndexData.data_url);
        }
        List<String> key_words = bdIndexData.key_words;
        Intrinsics.checkNotNullExpressionValue(key_words, "key_words");
        Object[] array = key_words.toArray(new String[0]);
        if (array != null) {
            searchableItemAttributeSetInitWithUniqueIdentifier.setKeyWords((String[]) array);
            if (LIZLLL(bdIndexData) > 0.0f) {
                searchableItemAttributeSetInitWithUniqueIdentifier.setRankingHint(LIZLLL(bdIndexData));
            }
            if (!TextUtils.isEmpty(bdIndexData.expiration_date)) {
                searchableItemAttributeSetInitWithUniqueIdentifier.setExpirationDate(simpleDateFormat.parse(bdIndexData.expiration_date));
            }
            return searchableItemAttributeSetInitWithUniqueIdentifier;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }
}
