package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0QVB, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QVB {

    @SerializedName("saliency_name_list")
    public final String[] LIZ = {"saliency_matting", "saliency_script_for_douyin"};

    @SerializedName("saliency_config")
    public final String LIZIZ = "\n            {\n                \"version\": \"1.0\",\n                \"mode\": 2,\n                \"size\": {\n                    \"height\": 1280,\n                    \"width\": 720\n                },\n                \"nodes\": [\n                    {\n                        \"name\": \"input_0\",\n                        \"type\": \"imageProducer\",\n                        \"config\":{\n                            \"keymaps\": {\n                                \"intParam\": {\n                                    \"input_channel\": 0\n                                }\n                            }\n                        }\n                    },\n                    {\n                        \"name\": \"nh_script_0\",\n                        \"type\": \"script\",\n                        \"config\": {\n                            \"keyMaps\": {\n                                \"intParam\": {\n                                    \"return_crop\": 1,\n                                    \"keep_rgb\": 0\n                                },\n                                \"stringParam\": {\n                                    \"model_name\": \"saliency_script_for_douyin\",\n                                    \"packed_model_group_key\": \"script\"\n                                }\n                            }\n                        }\n                    }\n                ],\n                \"links\": [\n                    {\n                        \"fromNode\": \"input_0\",\n                        \"fromIndex\": 0,\n                        \"toNode\": \"nh_script_0\",\n                        \"toIndex\": 0\n                    }\n                ],\n                \"extra\": {\n                    \"input\": [\n                        {\n                            \"name\": \"src_data_0\",\n                            \"inputType\": \"IMAGE_BUFFER\",\n                            \"dataSrc\": \"video_input\"\n                        }\n                    ],\n                    \"output\": [\n                        {\n                            \"name\": \"nh_script_0\",\n                            \"algorithmType\": \"script\",\n                            \"outputIndex\": 0,\n                            \"usage\": \"xxx\"\n                        }\n                    ],\n                    \"param\": []\n                }\n            }\n        ";

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZ;
    }
}
