package X;

import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectPanelModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405930Fp6 {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final EffectChannelResponse LIZ(EffectChannelModel channelModel) {
        Effect effect;
        Effect effect2;
        List<String> url_list;
        String str;
        List<String> url_list2;
        List<String> url_list3;
        String str2;
        List<String> url_list4;
        Intrinsics.checkNotNullParameter(channelModel, "channelModel");
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (Effect effect3 : channelModel.getEffect_list()) {
            map.put(effect3.getEffect_id(), effect3);
        }
        for (Effect effect4 : channelModel.getCollection_list()) {
            map2.put(effect4.getEffect_id(), effect4);
        }
        EffectChannelResponse effectChannelResponse = new EffectChannelResponse(null, null, null, null, new ArrayList(), new ArrayList(), new EffectPanelModel(null, null, new UrlModel(new ArrayList(), null, null, null), new ArrayList(), null, null), new ArrayList(), new ArrayList());
        effectChannelResponse.setPanel(this.LIZ);
        effectChannelResponse.setVersion(channelModel.getVersion());
        effectChannelResponse.setAll_category_effects(channelModel.getEffect_list());
        effectChannelResponse.setCollection_list(channelModel.getCollection_list());
        effectChannelResponse.setUrl_prefix(channelModel.getUrl_prefix());
        ArrayList arrayList = new ArrayList();
        if (!channelModel.getCategory_list().isEmpty()) {
            for (EffectCategoryModel effectCategoryModel : channelModel.getCategory_list()) {
                EffectCategoryResponse effectCategoryResponse = new EffectCategoryResponse("", "", "", null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), false, null);
                effectCategoryResponse.setId(effectCategoryModel.getId());
                effectCategoryResponse.setName(effectCategoryModel.getName());
                effectCategoryResponse.setKey(effectCategoryModel.getKey());
                UrlModel icon = effectCategoryModel.getIcon();
                if (icon != null && (url_list3 = icon.getUrl_list()) != null && (!url_list3.isEmpty())) {
                    UrlModel icon2 = effectCategoryModel.getIcon();
                    if (icon2 != null && (url_list4 = icon2.getUrl_list()) != null) {
                        str2 = url_list4.get(0);
                    } else {
                        str2 = null;
                    }
                    effectCategoryResponse.setIcon_normal_url(str2);
                }
                UrlModel icon_selected = effectCategoryModel.getIcon_selected();
                if (icon_selected != null && (url_list = icon_selected.getUrl_list()) != null && (!url_list.isEmpty())) {
                    UrlModel icon_selected2 = effectCategoryModel.getIcon_selected();
                    if (icon_selected2 != null && (url_list2 = icon_selected2.getUrl_list()) != null) {
                        str = url_list2.get(0);
                    } else {
                        str = null;
                    }
                    effectCategoryResponse.setIcon_selected_url(str);
                }
                ArrayList arrayList2 = new ArrayList();
                if (effectCategoryModel.getEffects() == null) {
                    C2318031Fhe.LIZ.getClass();
                    C2318031Fhe.LIZ("BuildEffectChannelResponse", "categoryModel is null");
                }
                List<String> effects = effectCategoryModel.getEffects();
                if (effects != null) {
                    Iterator<String> it = effects.iterator();
                    while (it.hasNext()) {
                        Object obj = map.get(it.next());
                        if (obj != null) {
                            arrayList2.add(obj);
                        }
                    }
                }
                effectCategoryResponse.setTotal_effects(arrayList2);
                effectCategoryResponse.setTags(effectCategoryModel.getTags());
                effectCategoryResponse.setTags_update_time(effectCategoryModel.getTags_updated_at());
                effectCategoryResponse.setCollection_effect(channelModel.getCollection_list());
                effectCategoryResponse.setExtra(effectCategoryModel.getExtra());
                effectCategoryResponse.set_default(effectCategoryModel.is_default());
                arrayList.add(effectCategoryResponse);
            }
        }
        effectChannelResponse.setCategory_responses(arrayList);
        for (Effect effect5 : channelModel.getEffect_list()) {
            if (effect5.getEffect_type() == 1) {
                ArrayList arrayList3 = new ArrayList();
                List<String> children = effect5.getChildren();
                if (children == null) {
                    children = new ArrayList<>();
                }
                Iterator<String> it2 = children.iterator();
                while (it2.hasNext()) {
                    Object obj2 = map2.get(it2.next());
                    if (obj2 != null) {
                        arrayList3.add(obj2);
                    }
                }
                effect5.setChild_effects(arrayList3);
            }
        }
        effectChannelResponse.setPanel_model(channelModel.getPanel_model());
        String front_effect_id = channelModel.getFront_effect_id();
        if (front_effect_id == null) {
            effect = null;
        } else {
            effect = (Effect) map.get(front_effect_id);
        }
        effectChannelResponse.setFront_effect(effect);
        String rear_effect_id = channelModel.getRear_effect_id();
        if (rear_effect_id == null) {
            effect2 = null;
        } else {
            effect2 = (Effect) map.get(rear_effect_id);
        }
        effectChannelResponse.setRear_effect(effect2);
        if (!this.LIZJ) {
            C2314821FcT c2314821FcT = C2314821FcT.LIZ;
            String str3 = this.LIZIZ;
            String str4 = this.LIZ;
            List<Effect> effect_list = channelModel.getEffect_list();
            c2314821FcT.getClass();
            C2314821FcT.LIZLLL(str3, str4, effect_list);
            C2314821FcT.LIZLLL(this.LIZIZ, this.LIZ, channelModel.getCollection_list());
        }
        return effectChannelResponse;
    }

    public C405930Fp6(String panel, String fileDirectory, boolean z) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(fileDirectory, "fileDirectory");
        this.LIZ = panel;
        this.LIZIZ = fileDirectory;
        this.LIZJ = z;
    }
}
